package es.banhobre.sensei;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import es.banhobre.sensei.AgendaAvisos.Aviso;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Avisos del check-in y de la sesión con Sensei cerrada. La web deja aquí la lista ya escrita y este receptor
 * mantiene una sola alarma, la del siguiente aviso. Al reiniciar o actualizar la app, Android borra las alarmas:
 * por eso la lista queda guardada y se vuelve a programar.
 */
public class AvisosReceiver extends BroadcastReceiver {

    static final String EXTRA_ABRIR = "abrir";
    private static final String CANAL = "avisos";
    private static final String CLAVE = "lista";
    private static final int ID_CHECKIN = 11;
    private static final int ID_SESION = 12;
    private static final int ID_PRUEBA = 13;

    @Override
    public void onReceive(Context contexto, Intent intent) {
        // Alarma cumplida, móvil reiniciado, app actualizada o cambio de hora: siempre lo mismo
        repasar(contexto);
    }

    /** Sustituye toda la lista. Se llama con la app en pantalla, así que los avisos ya enseñados se retiran. */
    static void programar(Context contexto, JSONArray lista) throws JSONException {
        leer(lista); // si no es válida, falla antes de borrar la anterior
        preferencias(contexto).edit().putString(CLAVE, lista.toString()).apply();
        NotificationManager avisador = contexto.getSystemService(NotificationManager.class);
        avisador.cancel(ID_CHECKIN);
        avisador.cancel(ID_SESION);
        ponerAlarma(contexto, leer(lista));
    }

    static void probar(Context contexto) {
        mostrar(contexto, new Aviso("prueba", 0, 0, "Los avisos funcionan", "Así te llegarán el check-in y la sesión."));
    }

    static void crearCanal(Context contexto) {
        NotificationChannel canal = new NotificationChannel(CANAL, "Check-in y sesión", NotificationManager.IMPORTANCE_DEFAULT);
        canal.setDescription("Recordatorio del check-in por la mañana y de la sesión antes de empezar");
        contexto.getSystemService(NotificationManager.class).createNotificationChannel(canal);
    }

    /** Falso si Fernando ha quitado los avisos de Sensei, o solo este canal, en los ajustes de Android. */
    static boolean permitidos(Context contexto) {
        crearCanal(contexto);
        NotificationManager avisador = contexto.getSystemService(NotificationManager.class);
        return avisador.areNotificationsEnabled()
            && avisador.getNotificationChannel(CANAL).getImportance() != NotificationManager.IMPORTANCE_NONE;
    }

    private static void repasar(Context contexto) {
        List<Aviso> lista;
        try {
            lista = leer(new JSONArray(preferencias(contexto).getString(CLAVE, "[]")));
        } catch (JSONException e) {
            return;
        }
        long ahora = System.currentTimeMillis();
        for (Aviso a : AgendaAvisos.tocan(lista, ahora)) mostrar(contexto, a);
        List<Aviso> quedan = AgendaAvisos.pendientes(lista, ahora);
        // Guardado inmediato: si no, un reinicio justo después repetiría el aviso
        preferencias(contexto).edit().putString(CLAVE, escribir(quedan).toString()).commit();
        ponerAlarma(contexto, quedan);
    }

    private static void ponerAlarma(Context contexto, List<Aviso> lista) {
        AlarmManager alarmas = contexto.getSystemService(AlarmManager.class);
        PendingIntent alarma = PendingIntent.getBroadcast(contexto, 0, new Intent(contexto, AvisosReceiver.class),
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        long cuando = AgendaAvisos.siguiente(lista, System.currentTimeMillis());
        if (cuando == 0) {
            alarmas.cancel(alarma);
        } else if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmas.canScheduleExactAlarms()) {
            alarmas.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, cuando, alarma);
        } else {
            alarmas.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, cuando, alarma); // puede llegar algo tarde
        }
    }

    private static void mostrar(Context contexto, Aviso a) {
        crearCanal(contexto);
        int id = a.tipo.equals("checkin") ? ID_CHECKIN : a.tipo.equals("sesion") ? ID_SESION : ID_PRUEBA;
        Intent abrir = new Intent(contexto, MainActivity.class)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP)
            .putExtra(EXTRA_ABRIR, a.tipo);
        contexto.getSystemService(NotificationManager.class).notify(id, new NotificationCompat.Builder(contexto, CANAL)
            .setSmallIcon(R.drawable.ic_sesion)
            .setContentTitle(a.titulo)
            .setContentText(a.texto)
            .setStyle(new NotificationCompat.BigTextStyle().bigText(a.texto))
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setAutoCancel(true)
            .setContentIntent(PendingIntent.getActivity(contexto, id, abrir,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE))
            .build());
    }

    private static SharedPreferences preferencias(Context contexto) {
        return contexto.getSharedPreferences("avisos", Context.MODE_PRIVATE);
    }

    private static List<Aviso> leer(JSONArray lista) throws JSONException {
        List<Aviso> r = new ArrayList<>();
        for (int i = 0; i < lista.length(); i++) {
            JSONObject o = lista.getJSONObject(i);
            r.add(new Aviso(o.getString("tipo"), o.getLong("cuando"), o.getLong("caduca"), o.getString("titulo"), o.optString("texto")));
        }
        return r;
    }

    private static JSONArray escribir(List<Aviso> lista) {
        JSONArray r = new JSONArray();
        try {
            for (Aviso a : lista) {
                r.put(new JSONObject().put("tipo", a.tipo).put("cuando", a.cuando).put("caduca", a.caduca)
                    .put("titulo", a.titulo).put("texto", a.texto));
            }
        } catch (JSONException e) {
            throw new IllegalStateException(e); // solo pasa con números no finitos: aquí no hay
        }
        return r;
    }
}
