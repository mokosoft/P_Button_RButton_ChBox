package mx.edu.tesoem.g7s12.p_chips_rbutton_chbox;

import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

/** Utilidades compartidas por las cuatro pantallas de la práctica. */
public final class Pantalla {

    private Pantalla() {
    }

    // ------------------------------------------------------------------ Bordes del sistema
    /** Edge-to-edge: deja libre el espacio de la barra de estado y de navegación. */
    public static void ajustarBordes(View raiz) {
        ViewCompat.setOnApplyWindowInsetsListener(raiz, (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });
    }

    // ------------------------------------------------------------------ Barra con regreso
    /** La flecha de navegación de la MaterialToolbar cierra la Activity y regresa al menú. */
    public static void configurarBarra(AppCompatActivity activity, int idBarra) {
        MaterialToolbar barra = activity.findViewById(idBarra);
        barra.setNavigationOnClickListener(v -> activity.finish());
    }
}
