package es.banhobre.sensei;

import java.util.ArrayList;
import java.util.List;

/** Decide qué avisos tocan y cuál es el siguiente. Sin nada de Android, para poder probarlo. */
final class AgendaAvisos {

    static final class Aviso {
        final String tipo; // «checkin» o «sesion»: un aviso nuevo sustituye al anterior del mismo tipo
        final long cuando;
        final long caduca; // pasada esta hora ya no sirve y no se enseña
        final String titulo;
        final String texto;

        Aviso(String tipo, long cuando, long caduca, String titulo, String texto) {
            this.tipo = tipo;
            this.cuando = cuando;
            this.caduca = caduca;
            this.titulo = titulo;
            this.texto = texto;
        }
    }

    private AgendaAvisos() {}

    /** Avisos cuya hora ha llegado y que todavía sirven (el móvil pudo estar apagado). */
    static List<Aviso> tocan(List<Aviso> avisos, long ahora) {
        List<Aviso> r = new ArrayList<>();
        for (Aviso a : avisos) if (a.cuando <= ahora && ahora < a.caduca) r.add(a);
        return r;
    }

    /** Los que quedan por llegar. */
    static List<Aviso> pendientes(List<Aviso> avisos, long ahora) {
        List<Aviso> r = new ArrayList<>();
        for (Aviso a : avisos) if (a.cuando > ahora) r.add(a);
        return r;
    }

    /** Hora del siguiente aviso, o 0 si no queda ninguno. */
    static long siguiente(List<Aviso> avisos, long ahora) {
        long r = 0;
        for (Aviso a : avisos) if (a.cuando > ahora && (r == 0 || a.cuando < r)) r = a.cuando;
        return r;
    }
}
