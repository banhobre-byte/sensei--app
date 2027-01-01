package es.banhobre.sensei;

import android.Manifest;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.PermissionState;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;
import org.json.JSONException;

/** Avisos del check-in y de la sesión. Va aparte de SenseiSonido para que la web sepa si esta APK los tiene. */
@CapacitorPlugin(name = "SenseiAvisos", permissions = { @Permission(alias = "avisos", strings = { Manifest.permission.POST_NOTIFICATIONS }) })
public class SenseiAvisosPlugin extends Plugin {

    private String abrir; // tipo del aviso que se acaba de tocar; la web lo recoge una vez

    @Override
    public void load() {
        recoger(getActivity().getIntent());
    }

    @Override
    protected void handleOnNewIntent(Intent intent) {
        super.handleOnNewIntent(intent);
        recoger(intent);
        if (abrir != null) getBridge().triggerWindowJSEvent("senseiAviso");
    }

    private void recoger(Intent intent) {
        // Al volver desde la lista de recientes, Android repite el último intent: ese no es un toque en el aviso
        if (intent == null || (intent.getFlags() & Intent.FLAG_ACTIVITY_LAUNCHED_FROM_HISTORY) != 0) return;
        String tipo = intent.getStringExtra(AvisosReceiver.EXTRA_ABRIR);
        if (tipo == null) return;
        intent.removeExtra(AvisosReceiver.EXTRA_ABRIR);
        abrir = tipo;
    }

    /** { avisos: [{ tipo, cuando, caduca, titulo, texto }] }: sustituye a los anteriores. Devuelve { permitidos }. */
    @PluginMethod
    public void programar(PluginCall call) {
        try {
            AvisosReceiver.programar(getContext(), call.getArray("avisos", new JSArray()));
        } catch (JSONException e) {
            call.reject("Avisos no válidos", e);
            return;
        }
        boolean hay = call.getArray("avisos", new JSArray()).length() > 0;
        if (hay && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && getPermissionState("avisos") == PermissionState.PROMPT) {
            requestPermissionForAlias("avisos", call, "permisoContestado");
        } else {
            responder(call);
        }
    }

    @PermissionCallback
    private void permisoContestado(PluginCall call) {
        responder(call);
    }

    @PluginMethod
    public void probar(PluginCall call) {
        AvisosReceiver.probar(getContext());
        responder(call);
    }

    private void responder(PluginCall call) {
        call.resolve(new JSObject().put("permitidos", AvisosReceiver.permitidos(getContext())));
    }

    /** Ajustes de notificaciones de Sensei en Android. */
    @PluginMethod
    public void abrirAjustes(PluginCall call) {
        getActivity().startActivity(new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
            .putExtra(Settings.EXTRA_APP_PACKAGE, getContext().getPackageName()));
        call.resolve();
    }

    /** { tipo } del aviso con el que se ha abierto la app, una sola vez. */
    @PluginMethod
    public void tocado(PluginCall call) {
        call.resolve(new JSObject().put("tipo", abrir == null ? "" : abrir));
        abrir = null;
    }
}
