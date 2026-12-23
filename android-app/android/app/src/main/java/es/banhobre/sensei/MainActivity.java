package es.banhobre.sensei;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(SenseiSonidoPlugin.class);
        super.onCreate(savedInstanceState);
    }
}
