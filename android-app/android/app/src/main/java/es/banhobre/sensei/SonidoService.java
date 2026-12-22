package es.banhobre.sensei;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import androidx.core.app.NotificationCompat;
import androidx.core.app.ServiceCompat;
import java.util.List;

/**
 * Mantiene la alarma, la voz y el metrónomo sonando aunque Sensei no esté en pantalla.
 * La pantalla le pasa la sesión entera (hora de fin de cada fase) y él la lleva solo hasta el final.
 * No pide el foco de audio a propósito: así suena junto a Netflix o la música sin pararlos.
 */
public class SonidoService extends Service implements MotorSonido.Avisos {

    static final class Sesion {
        final List<MotorSonido.Fase> fases;
        final int pasosPorMinuto;
        final float volumen;
        final String vozFinal;

        Sesion(List<MotorSonido.Fase> fases, int pasosPorMinuto, float volumen, String vozFinal) {
            this.fases = fases;
            this.pasosPorMinuto = pasosPorMinuto;
            this.volumen = volumen;
            this.vozFinal = vozFinal;
        }
    }

    private static final String CANAL = "sesion";
    private static final int AVISO = 1;
    private static final int HZ = 48000;
    private static final int BLOQUE = HZ / 50; // 20 ms

    private static SonidoService activo;
    private static Sesion sesion;

    private final Handler principal = new Handler(Looper.getMainLooper());
    private MotorSonido motor;
    private volatile Thread hilo; // el que está sonando ahora; null si no suena nada
    private PowerManager.WakeLock despierto;

    /** Empieza o cambia la sesión. Se llama con la app en pantalla o con el servicio ya en marcha. */
    static void poner(Context contexto, Sesion nueva) {
        sesion = nueva;
        if (activo != null) activo.aplicar();
        else contexto.startForegroundService(new Intent(contexto, SonidoService.class));
    }

    static void parar() {
        sesion = null;
        if (activo != null) activo.terminar();
    }

    @Override
    public void onCreate() {
        super.onCreate();
        activo = this;
        NotificationChannel canal = new NotificationChannel(CANAL, "Sesión en marcha", NotificationManager.IMPORTANCE_LOW);
        canal.setDescription("Fase y tiempo que queda mientras corres o descansas");
        getSystemService(NotificationManager.class).createNotificationChannel(canal);
        despierto = getSystemService(PowerManager.class).newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "sensei:sesion");
        Voz.preparar(this);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Android exige mostrar el aviso siempre, aunque la sesión se haya cancelado mientras arrancaba
        ServiceCompat.startForeground(this, AVISO, aviso(0),
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q ? ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK : 0);
        if (sesion == null) terminar();
        else aplicar();
        return START_NOT_STICKY;
    }

    private void aplicar() {
        Sesion s = sesion;
        long ahora = System.currentTimeMillis();
        long fin = s.fases.get(s.fases.size() - 1).fin;
        despierto.acquire(Math.max(0, fin - ahora) + 60_000);
        if (motor == null) motor = new MotorSonido(HZ, this);
        motor.configurar(s.fases, s.pasosPorMinuto, s.volumen, ahora);
        mostrarAviso(motor.indice());
        if (hilo == null) {
            hilo = new Thread(this::reproducir, "sensei-sonido");
            hilo.start();
        }
    }

    private boolean soyElHilo() {
        return hilo == Thread.currentThread();
    }

    private void reproducir() {
        android.os.Process.setThreadPriority(android.os.Process.THREAD_PRIORITY_URGENT_AUDIO);
        while (soyElHilo()) {
            try {
                reproducirEnPista(crearPista());
                if (soyElHilo()) Thread.sleep(200); // la salida de audio desapareció: se abre otra
            } catch (InterruptedException e) {
                return;
            } catch (RuntimeException e) {
                hilo = null;
                principal.post(this::terminar);
                return;
            }
        }
    }

    private static AudioTrack crearPista() {
        int minimo = AudioTrack.getMinBufferSize(HZ, AudioFormat.CHANNEL_OUT_MONO, AudioFormat.ENCODING_PCM_16BIT);
        return new AudioTrack.Builder()
            .setAudioAttributes(new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build())
            .setAudioFormat(new AudioFormat.Builder()
                .setSampleRate(HZ)
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build())
            .setBufferSizeInBytes(Math.max(minimo, BLOQUE * 2 * 8))
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build();
    }

    private void reproducirEnPista(AudioTrack pista) {
        try {
            pista.play();
            short[] bloque = new short[BLOQUE];
            long escritas = 0;
            double base = System.currentTimeMillis(); // hora real de la muestra 0
            while (soyElHilo()) {
                // Hora real a la que sonará la siguiente muestra. Si se separa del reloj (pausa del sistema,
                // cambio de auriculares), se corrige: las alarmas mandan sobre la continuidad.
                double enCola = escritas - (pista.getPlaybackHeadPosition() & 0xFFFFFFFFL);
                double real = System.currentTimeMillis() + enCola * 1000.0 / HZ;
                double prevista = base + escritas * 1000.0 / HZ;
                if (Math.abs(real - prevista) > 120) {
                    base += real - prevista;
                    prevista = real;
                }
                motor.generar(bloque, prevista);
                int n = pista.write(bloque, 0, bloque.length);
                if (n < 0) return;
                escritas += n;
                if (motor.terminado()) {
                    principal.post(this::acabarSesion);
                    if (soyElHilo()) hilo = null;
                    pista.stop(); // deja sonar lo que queda en la cola
                    return;
                }
            }
            pista.pause(); // parada a mano: silencio inmediato
        } finally {
            principal.postDelayed(pista::release, 1500);
        }
    }

    // ---- Avisos del motor (llegan desde el hilo de sonido) ----

    @Override
    public void cambio(int indice) {
        principal.post(() -> {
            Sesion s = sesion;
            if (s == null) return;
            Vibrator vibrador = getSystemService(Vibrator.class);
            if (vibrador != null) vibrador.vibrate(VibrationEffect.createWaveform(new long[] { 0, 400, 150, 400, 150, 400 }, -1));
            if (indice < s.fases.size()) mostrarAviso(indice);
            String voz = indice < s.fases.size() ? s.fases.get(indice).voz : s.vozFinal;
            // La voz espera a que termine la alarma, salvo que entretanto se pare o cambie la sesión
            principal.postDelayed(() -> { if (sesion == s) Voz.decir(voz); }, 900);
        });
    }

    @Override
    public void cuentaAtras(int segundos) {
        Voz.decir(String.valueOf(segundos));
    }

    // ---- Notificación ----

    private void mostrarAviso(int indice) {
        getSystemService(NotificationManager.class).notify(AVISO, aviso(indice));
    }

    private Notification aviso(int indice) {
        Sesion s = sesion;
        NotificationCompat.Builder b = new NotificationCompat.Builder(this, CANAL)
            .setSmallIcon(R.drawable.ic_sesion)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setCategory(NotificationCompat.CATEGORY_WORKOUT)
            .setForegroundServiceBehavior(NotificationCompat.FOREGROUND_SERVICE_IMMEDIATE)
            .setContentIntent(PendingIntent.getActivity(this, 0,
                new Intent(this, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP), PendingIntent.FLAG_IMMUTABLE));
        if (s == null || indice >= s.fases.size()) return b.setContentTitle("Sensei").build();
        b.setContentTitle(s.fases.get(indice).titulo)
            .setContentText(indice + 1 < s.fases.size() ? "Después: " + s.fases.get(indice + 1).titulo : "Última fase")
            .setWhen(s.fases.get(indice).fin)
            .setShowWhen(true)
            .setUsesChronometer(true)
            .setChronometerCountDown(true);
        return b.build();
    }

    // Tras la última alarma se deja tiempo a la voz antes de cerrar el servicio
    private void acabarSesion() {
        Sesion s = sesion;
        principal.postDelayed(() -> { if (sesion == s && hilo == null) terminar(); }, 8000);
    }

    private void terminar() {
        hilo = null;
        sesion = null;
        if (despierto != null && despierto.isHeld()) despierto.release();
        if (activo == this) activo = null;
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE);
        stopSelf();
    }

    @Override
    public void onDestroy() {
        hilo = null;
        if (despierto != null && despierto.isHeld()) despierto.release();
        if (activo == this) activo = null;
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
