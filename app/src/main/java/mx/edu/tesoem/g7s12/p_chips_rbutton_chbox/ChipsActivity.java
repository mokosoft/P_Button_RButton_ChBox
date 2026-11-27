package mx.edu.tesoem.g7s12.p_chips_rbutton_chbox;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

/** Demostración de los cuatro tipos de chip de Material 3 dentro de contenedores ChipGroup. */
public class ChipsActivity extends AppCompatActivity {

    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_chips);
        Pantalla.ajustarBordes(findViewById(R.id.main));
        tvResultado = findViewById(R.id.tvResultadoChips);
        configurarBarra();
        configurarFiltro();
        configurarSeleccionUnica();
        configurarEntrada();
        configurarAsistencia();
    }

    // ------------------------------------------------------------------ Barra superior
    private void configurarBarra() {
        Pantalla.configurarBarra(this, R.id.barraChips);
    }

    // ------------------------------------------------------------------ Chips de filtro
    /** Selección múltiple: el ChipGroup informa la lista de ids marcados en cada cambio. */
    private void configurarFiltro() {
        ChipGroup grupo = findViewById(R.id.cgFiltro);
        grupo.setOnCheckedStateChangeListener((g, ids) -> {
            List<String> nombres = new ArrayList<>();
            for (int id : ids) {
                Chip chip = g.findViewById(id);
                nombres.add(chip.getText().toString());
            }
            String lista = nombres.isEmpty()
                    ? getString(R.string.ninguno) : TextUtils.join(", ", nombres);
            mostrar(getString(R.string.res_filtro, lista));
        });
    }

    // ------------------------------------------------------------------ Selección única
    /** singleSelection + selectionRequired: siempre hay exactamente un chip marcado. */
    private void configurarSeleccionUnica() {
        ChipGroup grupo = findViewById(R.id.cgTurno);
        grupo.setOnCheckedStateChangeListener((g, ids) -> {
            Chip chip = g.findViewById(g.getCheckedChipId());
            mostrar(getString(R.string.res_turno, chip.getText()));
        });
    }

    // ------------------------------------------------------------------ Chips de entrada
    /** Crea un input chip con el texto escrito; su icono de cierre lo elimina del grupo. */
    private void configurarEntrada() {
        TextInputEditText etEtiqueta = findViewById(R.id.etEtiqueta);
        ChipGroup grupo = findViewById(R.id.cgEntrada);
        Button btnAgregar = findViewById(R.id.btnAgregar);
        btnAgregar.setOnClickListener(v -> {
            String texto = String.valueOf(etEtiqueta.getText()).trim();
            if (texto.isEmpty()) {
                etEtiqueta.setError(getString(R.string.error_etiqueta));
                return;
            }
            Chip chip = (Chip) getLayoutInflater().inflate(R.layout.item_chip_entrada, grupo, false);
            chip.setText(texto);
            chip.setOnCloseIconClickListener(c -> {
                grupo.removeView(c);
                mostrar(getString(R.string.res_quitada, texto));
            });
            grupo.addView(chip);
            etEtiqueta.setText("");
            WindowCompat.getInsetsController(getWindow(), etEtiqueta).hide(WindowInsetsCompat.Type.ime());
            mostrar(getString(R.string.res_agregada, texto));
        });
    }

    // ------------------------------------------------------------------ Asistencia y sugerencia
    /** Assist chip = acción; suggestion chips = atajos que completan el campo de texto. */
    private void configurarAsistencia() {
        Chip asistencia = findViewById(R.id.chipAsistencia);
        asistencia.setOnClickListener(v -> mostrar(getString(R.string.res_asistencia)));

        TextInputEditText etEtiqueta = findViewById(R.id.etEtiqueta);
        ChipGroup sugerencias = findViewById(R.id.cgSugerencias);
        for (int i = 0; i < sugerencias.getChildCount(); i++) {
            Chip chip = (Chip) sugerencias.getChildAt(i);
            chip.setOnClickListener(v -> {
                etEtiqueta.setText(chip.getText());
                mostrar(getString(R.string.res_sugerencia, chip.getText()));
            });
        }
    }

    // ------------------------------------------------------------------ Resultado
    private void mostrar(String mensaje) {
        tvResultado.setText(mensaje);
    }
}
