package mx.edu.tesoem.g7s12.p_chips_rbutton_chbox;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.snackbar.Snackbar;

/** Demostración de CheckBox: selección múltiple, estado indeterminado y estado de error. */
public class CheckBoxActivity extends AppCompatActivity {

    private MaterialCheckBox cbTodos;
    private MaterialCheckBox[] cbTemas;
    private TextView tvTemas;
    private boolean sincronizando = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_checkbox);
        Pantalla.ajustarBordes(findViewById(R.id.main));
        configurarBarra();
        configurarTemas();
        configurarReglamento();
    }

    // ------------------------------------------------------------------ Barra superior
    private void configurarBarra() {
        Pantalla.configurarBarra(this, R.id.barraCheckBox);
    }

    // ------------------------------------------------------------------ Casilla principal y temas
    /** La casilla principal marca o desmarca todas; queda indeterminada si solo hay algunas. */
    private void configurarTemas() {
        cbTodos = findViewById(R.id.cbTodos);
        tvTemas = findViewById(R.id.tvTemas);
        cbTemas = new MaterialCheckBox[] {
                findViewById(R.id.cbLayouts), findViewById(R.id.cbComponentes), findViewById(R.id.cbNavegacion)
        };
        cbTodos.addOnCheckedStateChangedListener((casilla, estado) -> {
            if (sincronizando || estado == MaterialCheckBox.STATE_INDETERMINATE) return;
            sincronizando = true;
            for (MaterialCheckBox tema : cbTemas) tema.setChecked(estado == MaterialCheckBox.STATE_CHECKED);
            sincronizando = false;
            actualizarTemas();
        });
        for (MaterialCheckBox tema : cbTemas) {
            tema.setOnCheckedChangeListener((boton, marcado) -> {
                if (!sincronizando) actualizarTemas();
            });
        }
        actualizarTemas();
    }

    private void actualizarTemas() {
        int marcados = 0;
        for (MaterialCheckBox tema : cbTemas) if (tema.isChecked()) marcados++;
        sincronizando = true;
        cbTodos.setCheckedState(marcados == 0 ? MaterialCheckBox.STATE_UNCHECKED
                : marcados == cbTemas.length ? MaterialCheckBox.STATE_CHECKED
                : MaterialCheckBox.STATE_INDETERMINATE);
        sincronizando = false;
        tvTemas.setText(getString(R.string.cb_contador, marcados, cbTemas.length));
    }

    // ------------------------------------------------------------------ Reglamento y validación
    /** setErrorShown(true) pinta la casilla con el rol de error hasta que el usuario la marca. */
    private void configurarReglamento() {
        MaterialCheckBox cbReglamento = findViewById(R.id.cbReglamento);
        Button btnInscribir = findViewById(R.id.btnInscribir);
        cbReglamento.setOnCheckedChangeListener((boton, marcado) -> {
            if (marcado) cbReglamento.setErrorShown(false);
        });
        btnInscribir.setOnClickListener(v -> {
            boolean acepto = cbReglamento.isChecked();
            cbReglamento.setErrorShown(!acepto);
            Snackbar.make(v, acepto ? R.string.cb_inscrito : R.string.cb_error, Snackbar.LENGTH_SHORT).show();
        });
    }
}
