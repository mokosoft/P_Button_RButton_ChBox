package mx.edu.tesoem.g7s12.p_chips_rbutton_chbox;

import android.app.Application;

import com.google.android.material.color.DynamicColors;

/**
 * Clase Application: se crea una sola vez, antes que cualquier Activity.
 * Activa Material You (color dinámico) en todas las Activities de la app.
 */
public class PracticaApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        DynamicColors.applyToActivitiesIfAvailable(this);
    }
}
