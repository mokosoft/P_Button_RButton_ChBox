package mx.edu.tesoem.g7s12.p_chips_rbutton_chbox;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.snackbar.Snackbar;

/** Demostración de RadioButton: un RadioGroup permite elegir una sola opción del conjunto. */
public class RadioActivity extends AppCompatActivity {

    private RadioGroup rgModalidad;
    private TextView tvModalidad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_radio);
        Pantalla.ajustarBordes(findViewById(R.id.main));
        configurarBarra();
        configurarGrupo();
        configurarAcciones();
    }

    // ------------------------------------------------------------------ Barra superior
    private void configurarBarra() {
        Pantalla.configurarBarra(this, R.id.barraRadio);
    }

    // ------------------------------------------------------------------ Grupo de RadioButton
    /** El listener recibe el id del RadioButton marcado, o View.NO_ID tras clearCheck(). */
    private void configurarGrupo() {
        rgModalidad = findViewById(R.id.rgModalidad);
        tvModalidad = findViewById(R.id.tvModalidad);
        rgModalidad.setOnCheckedChangeListener((grupo, id) -> actualizar(id));
        actualizar(rgModalidad.getCheckedRadioButtonId());
    }

    private void actualizar(int id) {
        if (id == View.NO_ID) {
            tvModalidad.setText(R.string.radio_sin_seleccion);
            return;
        }
        RadioButton marcado = findViewById(id);
        tvModalidad.setText(getString(R.string.radio_seleccion, marcado.getText()));
    }

    // ------------------------------------------------------------------ Acciones del formulario
    /** Limpiar desmarca todo el grupo; Confirmar valida que exista una opción elegida. */
    private void configurarAcciones() {
        Button btnLimpiar = findViewById(R.id.btnLimpiar);
        Button btnConfirmar = findViewById(R.id.btnConfirmar);
        btnLimpiar.setOnClickListener(v -> rgModalidad.clearCheck());
        btnConfirmar.setOnClickListener(v -> {
            int id = rgModalidad.getCheckedRadioButtonId();
            String mensaje = id == View.NO_ID
                    ? getString(R.string.radio_error)
                    : getString(R.string.radio_confirmada, ((RadioButton) findViewById(id)).getText());
            Snackbar.make(v, mensaje, Snackbar.LENGTH_SHORT).show();
        });
    }
}
