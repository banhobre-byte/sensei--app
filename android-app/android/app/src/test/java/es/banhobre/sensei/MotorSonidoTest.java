package es.banhobre.sensei;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;

public class MotorSonidoTest {

    private static final int HZ = 48000;
    private static final long T0 = 1_800_000_000_000L;

    private final List<String> avisos = new ArrayList<>();
    private final MotorSonido motor = new MotorSonido(HZ, new MotorSonido.Avisos() {
        @Override
        public void cambio(int indice) {
            avisos.add("cambio " + indice);
        }

        @Override
        public void cuentaAtras(int segundos) {
            avisos.add("" + segundos);
        }
    });

    private static MotorSonido.Fase fase(String titulo, int finSegundos, boolean metronomo) {
        return new MotorSonido.Fase(titulo, titulo, T0 + finSegundos * 1000L, metronomo);
    }

    /** Segundos (desde T0) en los que empieza cada sonido, sin contar los que llegan pegados al anterior. */
    private List<Double> generar(double desde, double segundos) {
        List<Double> inicios = new ArrayList<>();
        short[] bloque = new short[960];
        long ultimo = -HZ;
        int bloques = (int) Math.round(segundos * HZ / bloque.length);
        for (int b = 0; b < bloques; b++) {
            motor.generar(bloque, T0 + desde * 1000 + b * 20.0);
            for (int i = 0; i < bloque.length; i++) {
                long n = (long) b * bloque.length + i;
                if (Math.abs(bloque[i]) > 1500) {
                    if (n - ultimo > HZ * 0.03) inicios.add(desde + n / (double) HZ);
                    ultimo = n;
                }
            }
        }
        return inicios;
    }

    @Test
    public void suenaLaAlarmaEnCadaCambioYElMetronomoSoloAlTrotar() {
        motor.configurar(Arrays.asList(fase("Calentamiento", 4, false), fase("Trote", 10, true), fase("Caminar", 14, false)), 172, 0.6f, T0);
        List<Double> s = generar(0, 16);
        assertTrue(motor.terminado());
        assertEquals(Arrays.asList("3", "2", "1", "cambio 1", "3", "2", "1", "cambio 2", "3", "2", "1", "cambio 3"), avisos);
        // Margen de 30 ms: un paso justo antes de un pitido se funde con él
        for (double hora : new double[] { 4, 4.28, 4.56, 10, 10.28, 10.56, 14, 14.28, 14.56 }) {
            assertTrue("alarma en " + hora + ": " + s, s.stream().anyMatch(x -> Math.abs(x - hora) < 0.03));
        }
        assertTrue("silencio al calentar y al caminar", s.stream().noneMatch(x -> x < 3.99 || (x > 10.8 && x < 13.99) || x > 14.8));
        List<Double> pasos = new ArrayList<>();
        for (double x : s) if (x > 5 && x < 9.9) pasos.add(x);
        assertEquals(14, pasos.size());
        for (int i = 1; i < pasos.size(); i++) assertEquals(60.0 / 172, pasos.get(i) - pasos.get(i - 1), 0.001);
    }

    @Test
    public void trasDormirseAvisaUnaVezYSigueEnLaFaseActual() {
        motor.configurar(Arrays.asList(fase("A", 4, false), fase("B", 10, false), fase("C", 100, false)), 172, 0.6f, T0);
        generar(0, 0.5);
        generar(50, 1);
        assertEquals(Arrays.asList("cambio 2"), avisos);
        assertEquals(2, motor.indice());
    }

    @Test
    public void alRecolocarNoRepiteLasFasesPasadas() {
        motor.configurar(Arrays.asList(fase("A", 4, false), fase("B", 10, false)), 172, 0.6f, T0 + 5000);
        assertEquals(1, motor.indice());
        assertTrue(generar(5, 1).isEmpty());
        assertTrue(avisos.isEmpty());
    }
}
