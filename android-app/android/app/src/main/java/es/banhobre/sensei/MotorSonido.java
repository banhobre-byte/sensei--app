package es.banhobre.sensei;

import java.util.List;

/**
 * Genera el sonido de una sesión (metrónomo, alarmas) muestra a muestra, a partir de la hora real de fin de cada fase.
 * No usa nada de Android, así que se puede probar en cualquier ordenador.
 */
public class MotorSonido {

    /** Una fase de la sesión. `fin` es la hora real (ms) a la que termina. */
    public static class Fase {
        public final String titulo;
        public final String voz; // lo que se dice al empezar la fase (vacío: nada)
        public final long fin;
        public final boolean metronomo;

        public Fase(String titulo, String voz, long fin, boolean metronomo) {
            this.titulo = titulo;
            this.voz = voz;
            this.fin = fin;
            this.metronomo = metronomo;
        }
    }

    public interface Avisos {
        /** Empieza la fase `indice` (o ha terminado la sesión, si indice == número de fases). */
        void cambio(int indice);

        /** Quedan `segundos` para el cambio. */
        void cuentaAtras(int segundos);
    }

    private static final int CUENTA_DESDE = 3;

    private final int hz;
    private final float[] clic;
    private final float[] alarma;
    private final Avisos avisos;

    private List<Fase> fases;
    private double muestrasPorPaso;
    private float volumen;

    private int indice = 0;
    private double hastaPaso = 0;
    private int posClic = Integer.MAX_VALUE;
    private int posAlarma = Integer.MAX_VALUE;
    private int ultimaCuenta = 0;

    public MotorSonido(int hz, Avisos avisos) {
        this.hz = hz;
        this.avisos = avisos;
        this.clic = crearClic(hz);
        this.alarma = crearAlarma(hz);
    }

    /** Cambia el plan sin cortar el sonido. Las fases ya terminadas en `ahora` se saltan sin avisar. */
    public synchronized void configurar(List<Fase> fases, int pasosPorMinuto, float volumen, long ahora) {
        this.fases = fases;
        this.muestrasPorPaso = hz * 60.0 / pasosPorMinuto;
        this.volumen = volumen;
        this.hastaPaso = Math.min(hastaPaso, muestrasPorPaso);
        this.ultimaCuenta = 0;
        this.indice = 0;
        while (indice < fases.size() && fases.get(indice).fin <= ahora) indice++;
    }

    public synchronized int indice() {
        return indice;
    }

    /** Ha acabado la última fase y la alarma ya ha terminado de sonar. */
    public synchronized boolean terminado() {
        return fases == null || (indice >= fases.size() && posAlarma >= alarma.length);
    }

    /** Rellena `salida`; `inicio` es la hora real (ms, con decimales) a la que sonará la primera muestra. */
    public synchronized void generar(short[] salida, double inicio) {
        for (int i = 0; i < salida.length; i++) {
            double hora = inicio + i * 1000.0 / hz;
            // Si el móvil estuvo dormido pueden haber pasado varias fases: suena una alarma y se anuncia la actual
            boolean cambia = false;
            while (indice < fases.size() && hora >= fases.get(indice).fin) {
                indice++;
                cambia = true;
            }
            if (cambia) {
                posAlarma = 0;
                ultimaCuenta = 0;
                avisos.cambio(indice);
            }
            Fase fase = indice < fases.size() ? fases.get(indice) : null;
            if (fase != null) {
                int quedan = (int) Math.ceil((fase.fin - hora) / 1000.0);
                if (quedan >= 1 && quedan <= CUENTA_DESDE && quedan != ultimaCuenta) {
                    ultimaCuenta = quedan;
                    avisos.cuentaAtras(quedan);
                }
            }

            hastaPaso -= 1;
            if (hastaPaso <= 0) {
                hastaPaso += muestrasPorPaso;
                if (fase != null && fase.metronomo) posClic = 0;
            }
            float v = 0;
            if (posClic < clic.length) v += clic[posClic++] * volumen;
            if (posAlarma < alarma.length) v += alarma[posAlarma++];
            salida[i] = (short) (Math.max(-1f, Math.min(1f, v)) * 32767);
        }
    }

    // Mismos sonidos que la versión web
    private static float[] crearClic(int hz) {
        float[] s = new float[(int) (hz * 0.045)];
        for (int i = 0; i < s.length; i++) {
            double t = i / (double) hz;
            s[i] = (float) (Math.min(1, t / 0.001) * Math.exp(-t * 90)
                * (0.75 * Math.sin(2 * Math.PI * 1500 * t) + 0.25 * Math.sin(2 * Math.PI * 3000 * t)));
        }
        return s;
    }

    private static float[] crearAlarma(int hz) {
        float[] s = new float[(int) (hz * 0.8)];
        for (int n = 0; n < 3; n++) {
            double tono = n == 2 ? 1320 : 990;
            int desde = (int) (hz * 0.28 * n);
            int largo = (int) (hz * 0.22);
            for (int i = 0; i < largo; i++) {
                double t = i / (double) hz;
                double nivel = 0.4 * Math.min(1, Math.min(t / 0.01, (0.22 - t) / 0.06));
                s[desde + i] = (float) (nivel * Math.signum(Math.sin(2 * Math.PI * tono * t)));
            }
        }
        return s;
    }
}
