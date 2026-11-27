package mx.edu.tesoem.g7s12.p_chips_rbutton_chbox;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

/** Pantalla principal: título de la práctica y tres botones que abren cada demostración. */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        Pantalla.ajustarBordes(findViewById(R.id.main));
        configurarNavegacion();
    }

    // ------------------------------------------------------------------ Botones de navegación
    /** Cada botón crea un Intent explícito hacia la Activity de su componente. */
    private void configurarNavegacion() {
        abrirAlPulsar(R.id.btnChips, ChipsActivity.class);
        abrirAlPulsar(R.id.btnRadio, RadioActivity.class);
        abrirAlPulsar(R.id.btnCheckBox, CheckBoxActivity.class);
    }

    private void abrirAlPulsar(int idBoton, Class<?> destino) {
        Button boton = findViewById(idBoton);
        boton.setOnClickListener(v -> startActivity(new Intent(this, destino)));
    }
}
