package es.banhobre.sensei;

import android.Manifest;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.WindowManager;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.PermissionState;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/** Lo que la web de Sensei puede pedirle a Android. */
@CapacitorPlugin(name = "SenseiSonido", permissions = { @Permission(alias = "avisos", strings = { Manifest.permission.POST_NOTIFICATIONS }) })
public class SenseiSonidoPlugin extends Plugin {

    @Override
    public void load() {
        Voz.preparar(getContext());
    }

    /** { fases: [{ titulo, voz, fin, metronomo }], pasos, volumen (0-1), vozFinal } */
    @PluginMethod
    public void poner(PluginCall call) {
        List<MotorSonido.Fase> fases = new ArrayList<>();
        try {
            JSArray lista = call.getArray("fases", new JSArray());
            for (int i = 0; i < lista.length(); i++) {
                JSONObject f = lista.getJSONObject(i);
                fases.add(new MotorSonido.Fase(f.getString("titulo"), f.optString("voz"), f.getLong("fin"), f.optBoolean("metronomo")));
            }
        } catch (Exception e) {
            call.reject("Fases no válidas", e);
            return;
        }
        int pasos = Math.max(40, Math.min(300, call.getInt("pasos", 172)));
        float volumen = Math.max(0f, Math.min(1f, call.getFloat("volumen", 0.5f)));
        String vozFinal = call.getString("vozFinal", "");
        getActivity().runOnUiThread(() -> {
            if (fases.isEmpty() || fases.get(fases.size() - 1).fin <= System.currentTimeMillis()) {
                SonidoService.parar();
                call.resolve();
                return;
            }
            try {
                SonidoService.poner(getContext(), new SonidoService.Sesion(fases, pasos, volumen, vozFinal));
                call.resolve();
            } catch (RuntimeException e) {
                call.reject("Android no ha dejado empezar el sonido", e);
            }
        });
    }

    @PluginMethod
    public void parar(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            SonidoService.parar();
            call.resolve();
        });
    }

    @PluginMethod
    public void decir(PluginCall call) {
        Voz.decir(call.getString("texto", ""));
        call.resolve();
    }

    @PluginMethod
    public void callar(PluginCall call) {
        Voz.callar();
        call.resolve();
    }

    /** Evita que la pantalla se apague sola. */
    @PluginMethod
    public void pantalla(PluginCall call) {
        boolean encendida = call.getBoolean("encendida", false);
        getActivity().runOnUiThread(() -> {
            if (encendida) getActivity().getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            else getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            call.resolve();
        });
    }

    /** Permiso para mostrar la fase en curso en la barra de notificaciones. El sonido funciona también sin él. */
    @PluginMethod
    public void pedirAvisos(PluginCall call) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && getPermissionState("avisos") == PermissionState.PROMPT) {
            requestPermissionForAlias("avisos", call, "avisosContestado");
        } else {
            call.resolve();
        }
    }

    @com.getcapacitor.annotation.PermissionCallback
    private void avisosContestado(PluginCall call) {
        call.resolve();
    }

    /** Guarda un texto en Descargas: dentro de la app, el navegador no puede descargar archivos. */
    @PluginMethod
    public void guardarArchivo(PluginCall call) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            call.reject("No disponible en esta versión de Android");
            return;
        }
        ContentResolver archivos = getContext().getContentResolver();
        ContentValues datos = new ContentValues();
        datos.put(MediaStore.Downloads.DISPLAY_NAME, call.getString("nombre", "sensei.json"));
        datos.put(MediaStore.Downloads.MIME_TYPE, "application/json");
        datos.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
        try {
            Uri destino = archivos.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, datos);
            try (OutputStream salida = archivos.openOutputStream(destino)) {
                salida.write(call.getString("texto", "").getBytes(StandardCharsets.UTF_8));
            }
            call.resolve(new JSObject());
        } catch (Exception e) {
            call.reject("No se pudo guardar el archivo", e);
        }
    }
}
