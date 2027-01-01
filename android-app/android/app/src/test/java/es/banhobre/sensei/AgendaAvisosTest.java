package es.banhobre.sensei;

import static org.junit.Assert.assertEquals;

import es.banhobre.sensei.AgendaAvisos.Aviso;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.Test;

public class AgendaAvisosTest {

    private static final List<Aviso> LISTA = Arrays.asList(
        new Aviso("sesion", 300, 360, "s", ""),
        new Aviso("checkin", 100, 200, "c", ""),
        new Aviso("checkin", 500, 600, "c2", ""));

    @Test
    public void cadaAvisoSaleUnaVezASuHora() {
        assertEquals(100, AgendaAvisos.siguiente(LISTA, 50));
        assertEquals(0, AgendaAvisos.tocan(LISTA, 99).size());
        assertEquals("c", AgendaAvisos.tocan(LISTA, 100).get(0).titulo);
        List<Aviso> quedan = AgendaAvisos.pendientes(LISTA, 100);
        assertEquals(0, AgendaAvisos.tocan(quedan, 100).size());
        assertEquals(300, AgendaAvisos.siguiente(quedan, 100));
    }

    @Test
    public void unAvisoAtrasadoSaleSoloSiTodaviaSirve() {
        assertEquals(1, AgendaAvisos.tocan(LISTA, 350).size()); // el check-in ya caducó; la sesión no
        assertEquals(0, AgendaAvisos.tocan(LISTA, 360).size());
    }

    @Test
    public void sinAvisosNoHayAlarma() {
        assertEquals(0, AgendaAvisos.siguiente(LISTA, 500));
        assertEquals(0, AgendaAvisos.siguiente(Collections.emptyList(), 1));
    }
}
