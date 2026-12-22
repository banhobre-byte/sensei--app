package es.banhobre.sensei;

import android.content.Context;
import android.media.AudioAttributes;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

/** Voz del sistema en español. No pide el foco de audio, para no parar Netflix ni la música. */
final class Voz {

    private static TextToSpeech tts;
    private static boolean lista;
    private static String pendiente;

    private Voz() {}

    static synchronized void preparar(Context contexto) {
        if (tts != null) return;
        tts = new TextToSpeech(contexto.getApplicationContext(), Voz::alIniciar);
    }

    private static synchronized void alIniciar(int estado) {
        if (estado != TextToSpeech.SUCCESS || tts == null) {
            tts = null; // se volverá a intentar la próxima vez
            return;
        }
        tts.setLanguage(new Locale("es", "ES"));
        tts.setAudioAttributes(new AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_MEDIA)
            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
            .build());
        lista = true;
        if (pendiente != null) decir(pendiente);
        pendiente = null;
    }

    static synchronized void decir(String texto) {
        if (texto == null || texto.isEmpty()) return;
        if (lista) tts.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "sensei");
        else pendiente = texto;
    }

    static synchronized void callar() {
        pendiente = null;
        if (lista) tts.stop();
    }
}
