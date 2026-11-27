# Práctica · CheckBox, RadioButton y Chips con Material Design 3 y Material You en Android (Java)

> **Asignatura:** Diseño y Desarrollo de Interfaces Móviles · **Carrera:** Ingeniería en Sistemas Computacionales  
> **Institución:** TESOEM (TecNM) · **Autor:** M en S.C.D. Gustavo Moisés Romero González · **Versión:** 1.0 (25 de noviembre de 2026)


## Contenido

1. [Objetivo general](#objetivo-general)
2. [Objetivos específicos](#objetivos-específicos)
3. [Esquema de arquitectura](#esquema-de-arquitectura)
4. [Resumen de comandos](#resumen-de-comandos)
5. [1. Entorno y punto de partida](#1-entorno-y-punto-de-partida)
6. [2. Activar Material Design 3](#2-activar-material-design-3)
7. [3. Activar Material You (color dinámico)](#3-activar-material-you-color-dinámico)
8. [4. Cómo se aplica Material 3 a las vistas y componentes](#4-cómo-se-aplica-material-3-a-las-vistas-y-componentes)
9. [5. Estructura de la pantalla (activity_main.xml)](#5-estructura-de-la-pantalla-activitymainxml)
10. [6. TÍTULO DE LA PRÁCTICA](#6-título-de-la-práctica)
11. [7. BOTONES DE NAVEGACIÓN](#7-botones-de-navegación)
12. [8. La Activity: MainActivity.java](#8-la-activity-mainactivityjava)
13. [9. Estructura de la pantalla (activity_chips.xml)](#9-estructura-de-la-pantalla-activitychipsxml)
14. [10. BARRA SUPERIOR](#10-barra-superior)
15. [11. CHIPS DE FILTRO](#11-chips-de-filtro)
16. [12. SELECCIÓN ÚNICA](#12-selección-única)
17. [13. CHIPS DE ENTRADA](#13-chips-de-entrada)
18. [14. ASISTENCIA Y SUGERENCIA](#14-asistencia-y-sugerencia)
19. [15. Layout item_chip_entrada.xml](#15-layout-itemchipentradaxml)
20. [16. La Activity: ChipsActivity.java](#16-la-activity-chipsactivityjava)
21. [17. Estructura de la pantalla (activity_radio.xml)](#17-estructura-de-la-pantalla-activityradioxml)
22. [18. BARRA SUPERIOR](#18-barra-superior)
23. [19. GRUPO DE RADIOBUTTON](#19-grupo-de-radiobutton)
24. [20. ACCIONES DEL FORMULARIO](#20-acciones-del-formulario)
25. [21. La Activity: RadioActivity.java](#21-la-activity-radioactivityjava)
26. [22. Estructura de la pantalla (activity_checkbox.xml)](#22-estructura-de-la-pantalla-activitycheckboxxml)
27. [23. BARRA SUPERIOR](#23-barra-superior)
28. [24. CASILLA PRINCIPAL Y TEMAS](#24-casilla-principal-y-temas)
29. [25. REGLAMENTO Y VALIDACIÓN](#25-reglamento-y-validación)
30. [26. La Activity: CheckBoxActivity.java](#26-la-activity-checkboxactivityjava)
31. [27. Recursos y clases de la práctica](#27-recursos-y-clases-de-la-práctica)
32. [28. Compilación con Gradle](#28-compilación-con-gradle)
33. [29. Prueba en el emulador](#29-prueba-en-el-emulador)
34. [Conclusiones](#conclusiones)
35. [Preguntas de reflexión](#preguntas-de-reflexión)
36. [Retos de mejora](#retos-de-mejora)

---

## Objetivo general

Desarrollar en Java una aplicación Android de cuatro pantallas —un menú con el texto «Práctica de CheckButton, RadioButton y Chips» y tres botones que abren una Activity por componente— para comprender el funcionamiento, la utilidad y los casos de aplicación de los controles de selección CheckBox, RadioButton y Chip, integrados con Material Design 3 y el color dinámico de Material You.

---

## Objetivos específicos

- Navegar entre Activities con `Intent` explícitos desde tres botones Material (relleno, tonal y de contorno) y regresar con la flecha de una `MaterialToolbar`.
- Demostrar los cuatro tipos de chip de Material 3 (assist, filter, input y suggestion) dentro de contenedores `ChipGroup` con selección múltiple, selección única obligatoria y creación dinámica.
- Usar `RadioGroup` y `RadioButton` para una elección exclusiva: opción inicial, opción deshabilitada, `clearCheck()` y validación con `Snackbar`.
- Usar `MaterialCheckBox` para la selección múltiple con casilla principal en estado indeterminado y el estado de error de Material 3 (`setErrorShown`).
- Activar Material Design 3 (dependencia, tema `Theme.Material3.*` y `AppCompatActivity`) y explicar cómo el tema sustituye las vistas clásicas por sus versiones Material.
- Activar Material You con `DynamicColors` y comprobar en el emulador que la interfaz cambia de paleta.
- Aplicar Material 3 a vistas y componentes mediante roles de color (`?attr/…`), estilos por defecto, `style`, `textAppearance` y `shapeAppearance`.
- Compilar con Gradle, instalar con `adb` y documentar la aplicación con capturas reales del emulador.

---

## Esquema de arquitectura

La aplicación tiene una clase `Application` que activa el color dinámico y cuatro Activities. El menú abre cada demostración con un `Intent` explícito; cada demostración regresa con `finish()`.

<p align="center">
  <img src="docs/img/arbol_vistas.png" width="640" alt="Figura 1. Arquitectura de la aplicación: clase Application, cuatro Activities, sus layouts y componentes.">
  <br><em>Figura 1. Arquitectura de la aplicación: clase Application, cuatro Activities, sus layouts y componentes.</em>
</p>

---

## Resumen de comandos

| Comando | Descripción |
|---|---|
| `./gradlew assembleDebug` | Compila la variante debug y genera el APK. |
| `./gradlew :app:dependencies --configuration debugRuntimeClasspath` | Árbol de dependencias; confirma la versión de Material Components empaquetada. |
| `adb devices` | Dispositivos conectados y su estado. |
| `adb shell getprop <propiedad>` | Propiedad del sistema (arranque, versión, nivel de API). |
| `adb install -r app/build/outputs/apk/debug/app-debug.apk` | Instala el APK conservando los datos. |
| `adb shell am start -W -n <paquete>/.MainActivity` | Inicia la Activity y espera a que abra. |
| `adb shell am force-stop <paquete>` | Detiene la app para un inicio en frío. |
| `adb logcat -d -b crash` | Búfer de fallos; vacío = sin cierres inesperados. |
| `adb exec-out screencap -p > captura.png` | Captura PNG de la pantalla. |
| `adb shell cmd uimode night yes\|no` | Activa o desactiva el modo oscuro. |
| `adb shell settings put secure theme_customization_overlay_packages "'$PALETA'"` | Fuerza una paleta del sistema para probar Material You. |
| `adb shell settings delete secure theme_customization_overlay_packages` | Regresa a la paleta del fondo de pantalla. |
| `adb shell input tap X Y` | Simula un toque en la pantalla (se usó para interactuar y capturar). |

---

## 1. Entorno y punto de partida

Los tres componentes de esta práctica son **controles de selección**: permiten que el usuario elija sin escribir. Elegir el control correcto es una decisión de **UX**: comunica si las opciones se excluyen entre sí, si se puede elegir varias o si la elección es una acción.

| Componente | Funcionamiento (documentación de Material Components) | Utilidad | Casos de aplicación |
|---|---|---|---|
| `CheckBox` | «Checkboxes let users select one or more items from a list, or turn an item on or off». Estados: marcado, sin marcar e indeterminado, cada uno también en error. | Selección múltiple e independiente; aceptación explícita. | Lista de temas, permisos, «Acepto el reglamento», marcar todos en una lista. |
| `RadioButton` en `RadioGroup` | «Radio buttons let people select one option from a set of options». Al marcar uno, el `RadioGroup` desmarca los demás. | Elección exclusiva con todas las opciones visibles. | Modalidad de clase, tipo de envío, género gramatical, tamaño. |
| `Chip` en `ChipGroup` | Elemento compacto que representa una entrada, un atributo o una acción; `ChipGroup` acomoda los chips en filas y controla la selección. | Ahorra espacio; filtra, captura etiquetas o dispara acciones. | Filtros de búsqueda, etiquetas de un correo, turno, sugerencias rápidas. |

> **Jerarquía de clases (verificada con javap en Material 1.14.0).** `MaterialCheckBox` y `Chip` heredan de `AppCompatCheckBox`; `MaterialRadioButton` hereda de `AppCompatRadioButton`. Todos son, en última instancia, un `CompoundButton` de Android: tienen estado `checked` y avisan sus cambios con un listener. `ChipGroup` hereda de `FlowLayout`, un contenedor que pasa a la siguiente fila cuando los chips ya no caben.

La práctica parte de un proyecto **Empty Views Activity** creado en Android Studio con lenguaje Java. Los valores siguientes se leyeron de los archivos del proyecto al generar este manual.

| Elemento | Valor | Dónde se define |
|---|---|---|
| Paquete | `mx.edu.tesoem.g7s12.p_chips_rbutton_chbox` | `app/build.gradle.kts` |
| minSdk / targetSdk / compileSdk | 31 / 37 / 37 | `app/build.gradle.kts` |
| Versión de Java del código | 11 | `app/build.gradle.kts` |
| Android Gradle Plugin | 9.5.3 | `gradle/libs.versions.toml` |
| Material Components | 1.14.0 | `gradle/libs.versions.toml` |
| Gradle | 9.6.0 | `gradle/wrapper/gradle-wrapper.properties` |
| Tema base | `Theme.Material3.DayNight.NoActionBar` | `res/values/themes.xml` |

#### Archivos que crea o modifica la práctica

La tabla se obtuvo comparando las fechas de los archivos con las de la plantilla (`scripts/archivos_modificados.sh`). Cada archivo se muestra **completo, con números de línea**, en el paso donde se explica; los archivos largos se presentan en tramos consecutivos que juntos forman el archivo íntegro.

| Archivo | Estado | Propósito |
|---|---|---|
| `app/src/main/AndroidManifest.xml` | MODIFICADO | Registra PracticaApp y las tres Activities nuevas |
| `app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/CheckBoxActivity.java` | CREADO | Activity de CheckBox (indeterminado y error) |
| `app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` | CREADO | Activity de los cuatro tipos de chip |
| `app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/MainActivity.java` | MODIFICADO | Activity principal: lógica y listeners de la pantalla |
| `app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/Pantalla.java` | CREADO | Utilidades: edge-to-edge y flecha de regreso |
| `app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/PracticaApp.java` | CREADO | Application: activa Material You con DynamicColors |
| `app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/RadioActivity.java` | CREADO | Activity de RadioGroup y RadioButton |
| `app/src/main/res/drawable/ic_evento.xml` | CREADO | Icono vectorial del assist chip (color por rol del tema) |
| `app/src/main/res/layout/activity_checkbox.xml` | CREADO | Layout de la pantalla |
| `app/src/main/res/layout/activity_chips.xml` | CREADO | Layout de la pantalla |
| `app/src/main/res/layout/activity_main.xml` | MODIFICADO | Layout de la pantalla |
| `app/src/main/res/layout/activity_radio.xml` | CREADO | Layout de la pantalla |
| `app/src/main/res/layout/item_chip_entrada.xml` | CREADO | Plantilla del input chip que se crea en ejecución |
| `app/src/main/res/values-night/themes.xml` | MODIFICADO | Tema M3 oscuro con iconos claros en la barra de estado |
| `app/src/main/res/values/strings.xml` | MODIFICADO | Textos de las cuatro pantallas |
| `app/src/main/res/values/themes.xml` | MODIFICADO | Tema M3 con iconos oscuros en la barra de estado |
| `gradle/libs.versions.toml` | MODIFICADO | Material Components 1.10.0 → 1.14.0 |

---

## 2. Activar Material Design 3

**Material Design 3** (M3) es el sistema de diseño de Google: roles de color, escala tipográfica, formas, movimiento y especificación de cada componente. En vistas XML se implementa con la biblioteca **Material Components for Android** (`com.google.android.material:material`); según su guía «Getting started», los temas `Material3` existen desde la versión 1.5.0.

Activarlo requiere tres piezas: la **dependencia**, un **tema** que herede de `Theme.Material3.*` y una Activity que herede de **`AppCompatActivity`**.

`gradle/libs.versions.toml` · MODIFICADO · líneas 7–7 de 22

```toml
material = "1.14.0"
```

`gradle/libs.versions.toml` · MODIFICADO · líneas 16–16 de 22

```toml
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
```

`app/build.gradle.kts` · PLANTILLA · líneas 35–43 de 43

```kotlin
dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}
```

```bash
$ ./gradlew :app:dependencies --configuration debugRuntimeClasspath | grep "com.google.android.material"
\--- com.google.android.material:material:1.14.0
```

#### El tema

Un **tema** es un conjunto de atributos que se aplica a toda la app, a una Activity o a una jerarquía de vistas; un **estilo** se aplica a una sola vista (guía «Styles and themes» de Android). El tema se declara en `res/values/themes.xml` y se asigna con `android:theme` en el manifiesto.

`app/src/main/res/values/themes.xml` · MODIFICADO · completo, 10 líneas

```xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <!-- Tema base: hereda de Material 3 (DayNight sin ActionBar). Los colores salen de los
         roles del tema; DynamicColors (PracticaApp) los sustituye por la paleta del sistema. -->
    <style name="Base.Theme.P_Chips_RButton_ChBox" parent="Theme.Material3.DayNight.NoActionBar">
        <!-- Iconos oscuros en la barra de estado sobre la superficie clara (edge-to-edge) -->
        <item name="android:windowLightStatusBar">true</item>
    </style>

    <style name="Theme.P_Chips_RButton_ChBox" parent="Base.Theme.P_Chips_RButton_ChBox" />
</resources>
```

`app/src/main/res/values-night/themes.xml` · MODIFICADO · completo, 7 líneas

```xml
<resources xmlns:tools="http://schemas.android.com/tools">
    <!-- Variante para modo oscuro: mismos roles, valores oscuros del tema DayNight -->
    <style name="Base.Theme.P_Chips_RButton_ChBox" parent="Theme.Material3.DayNight.NoActionBar">
        <!-- Iconos claros en la barra de estado sobre la superficie oscura -->
        <item name="android:windowLightStatusBar">false</item>
    </style>
</resources>
```

> **ThemeEnforcement.** Si el tema de la app no es Material, al inflar un componente Material la biblioteca lanza `IllegalArgumentException: The style on this component requires your app theme to be Theme.MaterialComponents (or a descendant)` (clase `ThemeEnforcement`).

#### AppCompatActivity y el inflador Material

El tema M3 declara `viewInflaterClass = com.google.android.material.theme.MaterialComponentsViewInflater`. `AppCompatActivity` usa esa clase al inflar el XML, y la clase **sustituye las etiquetas clásicas por su versión Material**:

| Etiqueta en el XML | Objeto que realmente se crea | Método del inflador |
|---|---|---|
| `<Button>` | `com.google.android.material.button.MaterialButton` | `createButton()` |
| `<CheckBox>` | `com.google.android.material.checkbox.MaterialCheckBox` | `createCheckBox()` |
| `<RadioButton>` | `com.google.android.material.radiobutton.MaterialRadioButton` | `createRadioButton()` |
| `<TextView>` | `com.google.android.material.textview.MaterialTextView` | `createTextView()` |
| `<AutoCompleteTextView>` | `com.google.android.material.textfield.MaterialAutoCompleteTextView` | `createAutoCompleteTextView()` |

---

## 3. Activar Material You (color dinámico)

**Material You** es el nombre con que se conoce la personalización de Android 12 basada en el **color dinámico**: según la documentación de Android, el sistema detecta los colores principales del fondo de pantalla (o usa el color elegido por el usuario), extrae un color fuente y genera con él paletas tonales que las apps pueden adoptar.

Se activa con `DynamicColors` en `onCreate()` de una subclase de `Application`, que se instancia una sola vez y antes que cualquier Activity. En esta práctica es `PracticaApp`:

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/PracticaApp.java` · CREADO · completo, 18 líneas

```java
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
```

La clase se registra en el manifiesto con `android:name=".PracticaApp"`; sin ese registro Android usaría la clase `Application` por defecto y el color dinámico nunca se activaría.

`app/src/main/AndroidManifest.xml` · MODIFICADO · completo, 37 líneas

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application
        android:name=".PracticaApp"
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.P_Chips_RButton_ChBox">
        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:windowSoftInputMode="adjustResize">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
        <activity
            android:name=".ChipsActivity"
            android:exported="false"
            android:windowSoftInputMode="adjustResize" />
        <activity
            android:name=".RadioActivity"
            android:exported="false" />
        <activity
            android:name=".CheckBoxActivity"
            android:exported="false" />
    </application>

</manifest>
```

#### Qué hace DynamicColors internamente

1. **Comprueba la disponibilidad** con `DynamicColors.isDynamicColorAvailable()`: `false` si el nivel de API es menor que 31; `true` en API 33 o superior; en API 31–32 consulta una lista de fabricantes y marcas compatibles.
2. **Registra un callback de ciclo de vida** (`ActivityLifecycleCallbacks`) y, en `onActivityPreCreated()` de cada Activity (antes de inflar su layout), aplica el overlay del atributo `dynamicColorThemeOverlay`: `ThemeOverlay.Material3.DynamicColors.Light` o `.Dark`.
3. **Reasigna los roles**: por ejemplo `colorPrimary` pasa de `m3_sys_color_light_primary` (`#6750A4`) a `m3_sys_color_dynamic_light_primary`.
4. **Enlaza con el sistema**: ese color apunta a `@android:color/system_accent1_600` en API 31–33 y a `@android:color/system_primary_light` en API 34 o superior; Android los regenera cuando el usuario cambia el fondo o el color.

<p align="center">
  <img src="docs/img/cadena_tema_m3.png" width="380" alt="Figura 2. Cadena verificada en Material Components 1.14.0: cómo obtiene su color un botón Filled (modo claro).">
  <br><em>Figura 2. Cadena verificada en Material Components 1.14.0: cómo obtiene su color un botón Filled (modo claro).</em>
</p>

#### Prueba real: cambiar la paleta del sistema

La elección de «Fondo de pantalla y estilo» se guarda en la clave segura `theme_customization_overlay_packages`; escribirla con `adb` produce el mismo efecto. Se captura la app con la paleta original, se fuerza otra y se vuelve a capturar sin recompilar:

```bash
$ adb shell am force-stop mx.edu.tesoem.g7s12.p_chips_rbutton_chbox
$ adb shell am start -W -n mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity
Starting: Intent { cmp=mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity }
Status: ok
LaunchState: COLD
Activity: mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity
TotalTime: 718
WaitTime: 744
Complete
$ adb exec-out screencap -p > manuales/capturas/material_you_base.png
$ PALETA='{"android.theme.customization.system_palette":"2E7D32","android.theme.customization.accent_color":"2E7D32","android.theme.customization.color_source":"preset","android.theme.customization.theme_style":"TONAL_SPOT"}'
$ adb shell settings put secure theme_customization_overlay_packages "'$PALETA'"
$ adb shell settings get secure theme_customization_overlay_packages
{"android.theme.customization.system_palette":"2E7D32","android.theme.customization.accent_color":"2E7D32","android.theme.customization.color_source":"preset","android.theme.customization.theme_style":"TONAL_SPOT"}
$ adb shell am force-stop mx.edu.tesoem.g7s12.p_chips_rbutton_chbox
$ adb shell am start -W -n mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity
Starting: Intent { cmp=mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity }
Status: ok
LaunchState: COLD
Activity: mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity
TotalTime: 723
WaitTime: 725
Complete
$ adb exec-out screencap -p > manuales/capturas/material_you_2E7D32.png
$ adb shell settings delete secure theme_customization_overlay_packages
Deleted 1 rows
```

| Comando / parámetro | Significado |
|---|---|
| `PALETA='{…}'` | Variable con el JSON; las comillas simples protegen las comillas dobles internas. |
| `system_palette` / `accent_color` | Color fuente (hexadecimal sin `#`) del que se generan las paletas. |
| `color_source: preset` | Color elegido fijo, no extraído del fondo de pantalla. |
| `theme_style: TONAL_SPOT` | Estilo de generación de paletas (el predeterminado de Android). |
| `settings put\|get\|delete secure <clave>` | Escribe, lee o borra la clave; borrarla regresa a la paleta del fondo de pantalla. |
| `am force-stop` + `am start -W` | Reinicia la app en frío para que la Activity se cree con la nueva paleta. |
| `exec-out screencap -p > archivo.png` | Captura PNG de la pantalla guardada en el equipo anfitrión. |

<p align="center">
  <img src="docs/img/material_you_paletas.png" width="280" alt="Figura 3. Captura real, misma APK sin recompilar: izquierda, paleta del fondo del emulador; derecha, paleta generada desde #2E7D32.">
  <br><em>Figura 3. Captura real, misma APK sin recompilar: izquierda, paleta del fondo del emulador; derecha, paleta generada desde #2E7D32.</em>
</p>

---

## 4. Cómo se aplica Material 3 a las vistas y componentes

Un mismo atributo puede venir de varios lugares. La guía «Styles and themes» de Android fija esta precedencia, de mayor a menor: spans de texto, atributos asignados por código, atributos escritos en la vista, `style`, estilo por defecto del componente, tema y `android:textAppearance`.

| Mecanismo | Cómo se escribe | Efecto |
|---|---|---|
| Rol de color del tema | `?attr/colorPrimaryContainer` | Lee el valor del tema actual; cambia con modo oscuro y Material You. |
| Estilo por defecto | El tema define `materialButtonStyle`, `chipStyle`… | Se aplica cuando la etiqueta no trae `style`. |
| Estilo de la instancia | `style="@style/Widget.Material3.…"` | Solo esa vista; sus hijos no lo heredan. |
| Overlay del componente | `materialThemeOverlay` dentro del estilo | Redefine roles solo para ese componente (p. ej. `Widget.Material3.Button` → `ThemeOverlay.Material3.Button`). |
| Overlay de una vista | `android:theme="@style/ThemeOverlay…"` | Cambia el tema de la vista y de todos sus hijos (API 21+). |
| Escala tipográfica | `android:textAppearance="?attr/textAppearanceTitleMedium"` | 15 estilos: Display, Headline, Title, Body y Label en Large, Medium y Small. |
| Escala de formas | `app:shapeAppearanceOverlay` | Capa de forma sobre la forma por defecto del componente. |

#### Componentes de esta práctica

Cada etiqueta del layout lee del tema su **estilo por defecto**; ese estilo, a su vez, solo usa **roles de color** (`?attr/…`). Por eso ningún layout de la práctica escribe un color: el tema, el modo oscuro y Material You los resuelven.

| Vista → clase que se crea | Atributo del tema → estilo por defecto | Roles de color que usa |
|---|---|---|
| `Button` → `MaterialButton` | `materialButtonStyle` → `Widget.Material3.Button` | `colorPrimary`, `colorOnPrimary` |
| `CheckBox` → `MaterialCheckBox` | `checkboxStyle` → `Widget.Material3.CompoundButton.CheckBox` | `colorPrimary` (marcado e indeterminado), `colorError` (error) |
| `RadioButton` → `MaterialRadioButton` | `radioButtonStyle` → `Widget.Material3.CompoundButton.RadioButton` | `colorPrimary` (marcado) |
| `Chip` | `chipStyle` → `Widget.Material3.Chip.Assist` | `colorSecondaryContainer` (marcado), `colorOutline` (borde) |
| `ChipGroup` | `chipGroupStyle` → `Widget.Material3.ChipGroup` | Ninguno: acomoda y selecciona |
| `TextInputLayout` | `textInputStyle` → `?attr/textInputOutlinedStyle` | `colorPrimary` (enfocado), `colorOutline` |
| `MaterialToolbar` | `toolbarStyle` → `Widget.Material3.Toolbar` | Título con `?attr/textAppearanceTitleLarge` |
| `Snackbar` | `snackbarStyle` → `Widget.Material3.Snackbar` | `colorSurfaceInverse`, `colorOnSurfaceInverse` |

---

## 5. Estructura de la pantalla (activity_main.xml)

El inicio de `activity_main.xml` declara la raíz y los contenedores generales; cada sección marcada con un comentario `<!-- ===== -->` se explica en su propio paso.

`app/src/main/res/layout/activity_main.xml` · MODIFICADO · líneas 1–11 de 64

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="?attr/colorSurface"
    android:gravity="center"
    android:orientation="vertical"
    tools:context=".MainActivity">

```

<p align="center">
  <img src="docs/img/pantalla_activity_main.png" width="170" alt="Figura 4. Captura real: menú con el título solicitado y los tres botones (relleno, tonal y de contorno).">
  <br><em>Figura 4. Captura real: menú con el título solicitado y los tres botones (relleno, tonal y de contorno).</em>
</p>

---

## 6. TÍTULO DE LA PRÁCTICA

El texto solicitado se lee de `@string/titulo_practica` (nunca escrito en el layout, para poder traducirlo). La tipografía usa la escala de Material 3: `?attr/textAppearanceHeadlineSmall` para el título y `?attr/textAppearanceBodyMedium` para el subtítulo; el color sale de los roles `?attr/colorPrimary` y `?attr/colorOnSurfaceVariant`, por eso cambia con Material You y con el modo oscuro.

`app/src/main/res/layout/activity_main.xml` · MODIFICADO · líneas 12–35 de 64

```xml
    <!-- =========================================================
         1. TÍTULO DE LA PRÁCTICA
         ========================================================= -->
    <TextView
        android:id="@+id/tvTitulo"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="24dp"
        android:gravity="center"
        android:text="@string/titulo_practica"
        android:textAppearance="?attr/textAppearanceHeadlineSmall"
        android:textColor="?attr/colorPrimary" />

    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="24dp"
        android:layout_marginTop="8dp"
        android:layout_marginBottom="32dp"
        android:gravity="center"
        android:text="@string/subtitulo_practica"
        android:textAppearance="?attr/textAppearanceBodyMedium"
        android:textColor="?attr/colorOnSurfaceVariant" />

```

---

## 7. BOTONES DE NAVEGACIÓN

Los tres `<Button>` se inflan como `MaterialButton`. Sin atributo `style`, el primero toma el estilo por defecto del tema (`materialButtonStyle` = `Widget.Material3.Button`, botón relleno). Los otros dos aplican la jerarquía de énfasis de M3 con `style`: `Widget.Material3.Button.TonalButton` (énfasis medio, rol `colorSecondaryContainer`) y `Widget.Material3.Button.OutlinedButton` (énfasis bajo, borde `colorOutline`).

`app/src/main/res/layout/activity_main.xml` · MODIFICADO · líneas 36–64 de 64

```xml
    <!-- =========================================================
         2. BOTONES DE NAVEGACIÓN
         ========================================================= -->
    <Button
        android:id="@+id/btnChips"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="24dp"
        android:text="@string/btn_chips" />

    <Button
        android:id="@+id/btnRadio"
        style="@style/Widget.Material3.Button.TonalButton"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="24dp"
        android:layout_marginTop="8dp"
        android:text="@string/btn_radio" />

    <Button
        android:id="@+id/btnCheckBox"
        style="@style/Widget.Material3.Button.OutlinedButton"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="24dp"
        android:layout_marginTop="8dp"
        android:text="@string/btn_checkbox" />

</LinearLayout>
```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/MainActivity.java` · MODIFICADO · líneas 22–34 de 34

```java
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
```

---

## 8. La Activity: MainActivity.java

`MainActivity` es la Activity con el filtro `LAUNCHER` en el manifiesto. `configurarNavegacion()` reutiliza `abrirAlPulsar()` para los tres botones: cada uno construye un **Intent explícito** (`new Intent(this, Destino.class)`) y lo entrega a `startActivity()`. La nueva Activity se apila encima; al llamar `finish()` en ella se regresa al menú.

`AppCompatActivity` usa el inflador Material del tema. `onCreate()` infla el layout con `setContentView()` (el color dinámico ya se aplicó en `onActivityPreCreated`) y engancha los listeners de cada componente.

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/MainActivity.java` · MODIFICADO · líneas 1–21 de 34

```java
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

```

---

## 9. Estructura de la pantalla (activity_chips.xml)

El inicio de `activity_chips.xml` declara la raíz y los contenedores generales; cada sección marcada con un comentario `<!-- ===== -->` se explica en su propio paso.

`app/src/main/res/layout/activity_chips.xml` · CREADO · líneas 1–11 de 188

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="?attr/colorSurface"
    android:orientation="vertical"
    tools:context=".ChipsActivity">

```

---

## 10. BARRA SUPERIOR

Las tres pantallas de demostración usan una `MaterialToolbar`: `app:navigationIcon="?attr/homeAsUpIndicator"` toma la flecha de regreso del tema y `navigationContentDescription` la describe para TalkBack (accesibilidad). En Java, `Pantalla.configurarBarra()` asocia la flecha con `finish()`. El estilo por defecto `Widget.Material3.Toolbar` aplica `?attr/textAppearanceTitleLarge` al título.

`app/src/main/res/layout/activity_chips.xml` · CREADO · líneas 12–33 de 188

```xml
    <!-- =========================================================
         3. BARRA SUPERIOR
         ========================================================= -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/barraChips"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        app:navigationContentDescription="@string/regresar"
        app:navigationIcon="?attr/homeAsUpIndicator"
        app:title="@string/btn_chips" />

    <androidx.core.widget.NestedScrollView
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_weight="1">

        <LinearLayout
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:orientation="vertical"
            android:padding="16dp">

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` · CREADO · líneas 38–42 de 115

```java
    // ------------------------------------------------------------------ Barra superior
    private void configurarBarra() {
        Pantalla.configurarBarra(this, R.id.barraChips);
    }

```

---

## 11. CHIPS DE FILTRO

**Filter chips** — «use tags or descriptive words to filter content» (Chip.md). El estilo `Widget.Material3.Chip.Filter` (verificado) declara `android:checkable=true` y un `checkedIcon` (la palomita). El `ChipGroup` sin `singleSelection` permite **selección múltiple**.

En Java, `setOnCheckedStateChangeListener` entrega la **lista de ids** marcados en cada cambio; se busca cada `Chip` por id y se unen sus textos con `TextUtils.join`. Marcado, el chip usa `?attr/colorSecondaryContainer` de fondo (selector `m3_chip_background_color`) y pierde el borde.

`app/src/main/res/layout/activity_chips.xml` · CREADO · líneas 34–73 de 188

```xml
            <!-- =========================================================
                 4. CHIPS DE FILTRO
                 ========================================================= -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/chips_filtro"
                android:textAppearance="?attr/textAppearanceTitleSmall" />

            <com.google.android.material.chip.ChipGroup
                android:id="@+id/cgFiltro"
                android:layout_width="match_parent"
                android:layout_height="wrap_content">

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Filter"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:checked="true"
                    android:text="@string/chip_java" />

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Filter"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_xml" />

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Filter"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_gradle" />

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Filter"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_sql" />
            </com.google.android.material.chip.ChipGroup>

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` · CREADO · líneas 43–58 de 115

```java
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

```

<p align="center">
  <img src="docs/img/s04_chips_filtro.png" width="360" alt="Figura 5. Captura real: Java, XML y Gradle marcados (fondo colorSecondaryContainer y palomita); SQL sin marcar con borde colorOutline.">
  <br><em>Figura 5. Captura real: Java, XML y Gradle marcados (fondo colorSecondaryContainer y palomita); SQL sin marcar con borde colorOutline.</em>
</p>

---

## 12. SELECCIÓN ÚNICA

Un `ChipGroup` con `app:singleSelection="true"` se comporta como un grupo de radio; `app:selectionRequired="true"` impide desmarcar el último chip («at least one option should be chosen») y `app:checkedChip` fija la opción inicial. La documentación de Material 3 usa chips de filtro para este caso, por eso se conserva `Widget.Material3.Chip.Filter`.

`getCheckedChipId()` devuelve el id marcado (`View.NO_ID` si no hay selección única). **Utilidad:** opciones cortas y horizontales que en radio ocuparían varias filas, como turno o talla.

`app/src/main/res/layout/activity_chips.xml` · CREADO · líneas 74–111 de 188

```xml
            <!-- =========================================================
                 5. SELECCIÓN ÚNICA
                 ========================================================= -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="16dp"
                android:text="@string/chips_turno"
                android:textAppearance="?attr/textAppearanceTitleSmall" />

            <com.google.android.material.chip.ChipGroup
                android:id="@+id/cgTurno"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                app:checkedChip="@id/chipMatutino"
                app:selectionRequired="true"
                app:singleSelection="true">

                <com.google.android.material.chip.Chip
                    android:id="@+id/chipMatutino"
                    style="@style/Widget.Material3.Chip.Filter"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_matutino" />

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Filter"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_vespertino" />

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Filter"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_mixto" />
            </com.google.android.material.chip.ChipGroup>

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` · CREADO · líneas 59–68 de 115

```java
    // ------------------------------------------------------------------ Selección única
    /** singleSelection + selectionRequired: siempre hay exactamente un chip marcado. */
    private void configurarSeleccionUnica() {
        ChipGroup grupo = findViewById(R.id.cgTurno);
        grupo.setOnCheckedStateChangeListener((g, ids) -> {
            Chip chip = g.findViewById(g.getCheckedChipId());
            mostrar(getString(R.string.res_turno, chip.getText()));
        });
    }

```

<p align="center">
  <img src="docs/img/s05_seleccion_unica.png" width="360" alt="Figura 6. Captura real: selección única obligatoria; al elegir Vespertino se desmarcó Matutino.">
  <br><em>Figura 6. Captura real: selección única obligatoria; al elegir Vespertino se desmarcó Matutino.</em>
</p>

---

## 13. CHIPS DE ENTRADA

**Input chips** — «represent a discrete piece of information in compact form» (Chip.md): etiquetas, contactos o destinatarios. Se crean en tiempo de ejecución: `getLayoutInflater().inflate(R.layout.item_chip_entrada, grupo, false)` construye un `Chip` con estilo `Widget.Material3.Chip.Input` (icono de cierre visible); `addView()` lo agrega al `ChipGroup`.

`setOnCloseIconClickListener` responde a la «×» y quita el chip con `removeView()`. Si el campo está vacío, `setError()` muestra el error del `TextInputLayout`. Al agregar, `WindowInsetsControllerCompat.hide(ime())` oculta el teclado para que el usuario vea el resultado.

`app/src/main/res/layout/activity_chips.xml` · CREADO · líneas 112–140 de 188

```xml
            <!-- =========================================================
                 6. CHIPS DE ENTRADA
                 ========================================================= -->
            <com.google.android.material.textfield.TextInputLayout
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="16dp"
                android:hint="@string/chips_entrada">

                <com.google.android.material.textfield.TextInputEditText
                    android:id="@+id/etEtiqueta"
                    android:layout_width="match_parent"
                    android:layout_height="wrap_content"
                    android:inputType="text"
                    android:maxLines="1" />
            </com.google.android.material.textfield.TextInputLayout>

            <Button
                android:id="@+id/btnAgregar"
                style="@style/Widget.Material3.Button.TonalButton"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/btn_agregar" />

            <com.google.android.material.chip.ChipGroup
                android:id="@+id/cgEntrada"
                android:layout_width="match_parent"
                android:layout_height="wrap_content" />

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` · CREADO · líneas 69–93 de 115

```java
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

```

<p align="center">
  <img src="docs/img/s06_chips_entrada.png" width="360" alt="Figura 7. Captura real: tres input chips creados desde el campo de texto, cada uno con icono de cierre.">
  <br><em>Figura 7. Captura real: tres input chips creados desde el campo de texto, cada uno con icono de cierre.</em>
</p>

---

## 14. ASISTENCIA Y SUGERENCIA

**Assist chip** — acciones inteligentes o automatizadas («Agendar práctica»). Es el estilo por defecto del tema (`chipStyle` = `Widget.Material3.Chip.Assist`), por eso la etiqueta no lleva `style`; su overlay `ThemeOverlay.Material3.Chip.Assist` define `colorControlNormal = ?attr/colorPrimary`, color con el que se pinta el icono `ic_evento` (su `fillColor` es `?attr/colorControlNormal`, no un color fijo).

**Suggestion chips** — «help narrow a user’s intent by presenting dynamically generated suggestions». Al pulsarlos, el texto pasa al campo de entrada. El estilo `Widget.Material3.Chip.Suggestion` es *checkable* (verificado), por eso el último pulsado queda resaltado.

`app/src/main/res/layout/activity_chips.xml` · CREADO · líneas 141–188 de 188

```xml
            <!-- =========================================================
                 7. ASISTENCIA Y SUGERENCIA
                 ========================================================= -->
            <TextView
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:layout_marginTop="16dp"
                android:text="@string/chips_asistencia"
                android:textAppearance="?attr/textAppearanceTitleSmall" />

            <com.google.android.material.chip.Chip
                android:id="@+id/chipAsistencia"
                android:layout_width="wrap_content"
                android:layout_height="wrap_content"
                android:text="@string/chip_asistencia"
                app:chipIcon="@drawable/ic_evento" />

            <com.google.android.material.chip.ChipGroup
                android:id="@+id/cgSugerencias"
                android:layout_width="match_parent"
                android:layout_height="wrap_content">

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Suggestion"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_sug_android" />

                <com.google.android.material.chip.Chip
                    style="@style/Widget.Material3.Chip.Suggestion"
                    android:layout_width="wrap_content"
                    android:layout_height="wrap_content"
                    android:text="@string/chip_sug_material" />
            </com.google.android.material.chip.ChipGroup>

            <TextView
                android:id="@+id/tvResultadoChips"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:layout_marginTop="16dp"
                android:background="?attr/colorSecondaryContainer"
                android:padding="12dp"
                android:text="@string/res_inicial"
                android:textAppearance="?attr/textAppearanceBodyMedium"
                android:textColor="?attr/colorOnSecondaryContainer" />
        </LinearLayout>
    </androidx.core.widget.NestedScrollView>
</LinearLayout>
```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` · CREADO · líneas 94–110 de 115

```java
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

```

<p align="center">
  <img src="docs/img/s07_asistencia_sugerencia.png" width="360" alt="Figura 8. Captura real: assist chip con icono y suggestion chips; el resultado de la acción aparece abajo.">
  <br><em>Figura 8. Captura real: assist chip con icono y suggestion chips; el resultado de la acción aparece abajo.</em>
</p>

---

## 15. Layout item_chip_entrada.xml

Plantilla de un solo `Chip` que la Activity infla cada vez que se agrega una etiqueta. Separarla en un layout permite definir el estilo en XML y no en Java. `android:checkable="false"` evita que el chip de entrada quede marcado al tocarlo.

`app/src/main/res/layout/item_chip_entrada.xml` · CREADO · completo, 7 líneas

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Plantilla de un input chip; ChipsActivity la infla cada vez que se agrega una etiqueta. -->
<com.google.android.material.chip.Chip xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/Widget.Material3.Chip.Input"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:checkable="false" />
```

---

## 16. La Activity: ChipsActivity.java

`onCreate()` llama un método por cada sección del layout. El tramo «Resultado» centraliza la salida en `tvResultadoChips`, cuyo fondo usa los roles `colorSecondaryContainer` / `colorOnSecondaryContainer`.

`AppCompatActivity` usa el inflador Material del tema. `onCreate()` infla el layout con `setContentView()` (el color dinámico ya se aplicó en `onActivityPreCreated`) y engancha los listeners de cada componente.

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` · CREADO · líneas 1–37 de 115

```java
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

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/ChipsActivity.java` · CREADO · líneas 111–115 de 115

```java
    // ------------------------------------------------------------------ Resultado
    private void mostrar(String mensaje) {
        tvResultado.setText(mensaje);
    }
}
```

---

## 17. Estructura de la pantalla (activity_radio.xml)

El inicio de `activity_radio.xml` declara la raíz y los contenedores generales; cada sección marcada con un comentario `<!-- ===== -->` se explica en su propio paso.

`app/src/main/res/layout/activity_radio.xml` · CREADO · líneas 1–11 de 99

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="?attr/colorSurface"
    android:orientation="vertical"
    tools:context=".RadioActivity">

```

---

## 18. BARRA SUPERIOR

`app/src/main/res/layout/activity_radio.xml` · CREADO · líneas 12–22 de 99

```xml
    <!-- =========================================================
         8. BARRA SUPERIOR
         ========================================================= -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/barraRadio"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        app:navigationContentDescription="@string/regresar"
        app:navigationIcon="?attr/homeAsUpIndicator"
        app:title="@string/btn_radio" />

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/RadioActivity.java` · CREADO · líneas 32–36 de 69

```java
    // ------------------------------------------------------------------ Barra superior
    private void configurarBarra() {
        Pantalla.configurarBarra(this, R.id.barraRadio);
    }

```

---

## 19. GRUPO DE RADIOBUTTON

Un `RadioGroup` (un `LinearLayout` vertical) agrupa los botones: «Selecting a RadioButton in a RadioGroup will deselect all other buttons in that group». `android:checkedButton` fija la opción inicial; la opción «Sabatina» con `android:enabled="false"` muestra el estado deshabilitado con opacidad reducida.

Cada `<RadioButton>` se infla como `MaterialRadioButton` con el estilo por defecto `Widget.Material3.CompoundButton.RadioButton`; marcado, su círculo usa `?attr/colorPrimary` (macro `m3_comp_radio_button_selected_icon_color`). En Java, `setOnCheckedChangeListener` recibe el id marcado o `View.NO_ID` tras `clearCheck()`.

> **Cuándo usar RadioButton.** «Use radio buttons when the user needs to see all available options» (RadioButton.md). Si las opciones pueden ocultarse, la misma guía sugiere un menú desplegable, que ocupa menos espacio.

`app/src/main/res/layout/activity_radio.xml` · CREADO · líneas 23–75 de 99

```xml
    <!-- =========================================================
         9. GRUPO DE RADIOBUTTON
         ========================================================= -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="16dp"
        android:text="@string/radio_pregunta"
        android:textAppearance="?attr/textAppearanceTitleMedium" />

    <RadioGroup
        android:id="@+id/rgModalidad"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="16dp"
        android:checkedButton="@id/rbPresencial">

        <RadioButton
            android:id="@+id/rbPresencial"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/radio_presencial" />

        <RadioButton
            android:id="@+id/rbEnLinea"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/radio_en_linea" />

        <RadioButton
            android:id="@+id/rbHibrida"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:text="@string/radio_hibrida" />

        <RadioButton
            android:id="@+id/rbSabatina"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:enabled="false"
            android:text="@string/radio_sabatina" />
    </RadioGroup>

    <TextView
        android:id="@+id/tvModalidad"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_margin="16dp"
        android:background="?attr/colorSecondaryContainer"
        android:padding="12dp"
        android:textAppearance="?attr/textAppearanceBodyMedium"
        android:textColor="?attr/colorOnSecondaryContainer" />

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/RadioActivity.java` · CREADO · líneas 37–54 de 69

```java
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

```

<p align="center">
  <img src="docs/img/s09_grupo_radiobutton.png" width="360" alt="Figura 9. Captura real: RadioGroup con una opción marcada (colorPrimary) y una deshabilitada.">
  <br><em>Figura 9. Captura real: RadioGroup con una opción marcada (colorPrimary) y una deshabilitada.</em>
</p>

---

## 20. ACCIONES DEL FORMULARIO

«Limpiar» (botón de contorno, acción secundaria) ejecuta `clearCheck()`; «Confirmar» (botón relleno, acción principal) valida con `getCheckedRadioButtonId()`. El resultado se informa con un `Snackbar` (estilo por defecto `Widget.Material3.Snackbar`), mensaje breve que desaparece solo y no bloquea la pantalla.

`app/src/main/res/layout/activity_radio.xml` · CREADO · líneas 76–99 de 99

```xml
    <!-- =========================================================
         10. ACCIONES DEL FORMULARIO
         ========================================================= -->
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:gravity="end"
        android:paddingHorizontal="16dp">

        <Button
            android:id="@+id/btnLimpiar"
            style="@style/Widget.Material3.Button.OutlinedButton"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:layout_marginEnd="8dp"
            android:text="@string/btn_limpiar" />

        <Button
            android:id="@+id/btnConfirmar"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:text="@string/btn_confirmar" />
    </LinearLayout>
</LinearLayout>
```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/RadioActivity.java` · CREADO · líneas 55–69 de 69

```java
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
```

<p align="center">
  <img src="docs/img/s10_acciones_formulario.png" width="280" alt="Figura 10. Captura real: izquierda, confirmación con Snackbar; derecha, tras «Limpiar» y «Confirmar» sin selección.">
  <br><em>Figura 10. Captura real: izquierda, confirmación con Snackbar; derecha, tras «Limpiar» y «Confirmar» sin selección.</em>
</p>

---

## 21. La Activity: RadioActivity.java

`AppCompatActivity` usa el inflador Material del tema. `onCreate()` infla el layout con `setContentView()` (el color dinámico ya se aplicó en `onActivityPreCreated`) y engancha los listeners de cada componente.

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/RadioActivity.java` · CREADO · líneas 1–31 de 69

```java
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

```

---

## 22. Estructura de la pantalla (activity_checkbox.xml)

El inicio de `activity_checkbox.xml` declara la raíz y los contenedores generales; cada sección marcada con un comentario `<!-- ===== -->` se explica en su propio paso.

`app/src/main/res/layout/activity_checkbox.xml` · CREADO · líneas 1–11 de 90

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    xmlns:tools="http://schemas.android.com/tools"
    android:id="@+id/main"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="?attr/colorSurface"
    android:orientation="vertical"
    tools:context=".CheckBoxActivity">

```

---

## 23. BARRA SUPERIOR

`app/src/main/res/layout/activity_checkbox.xml` · CREADO · líneas 12–22 de 90

```xml
    <!-- =========================================================
         11. BARRA SUPERIOR
         ========================================================= -->
    <com.google.android.material.appbar.MaterialToolbar
        android:id="@+id/barraCheckBox"
        android:layout_width="match_parent"
        android:layout_height="?attr/actionBarSize"
        app:navigationContentDescription="@string/regresar"
        app:navigationIcon="?attr/homeAsUpIndicator"
        app:title="@string/btn_checkbox" />

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/CheckBoxActivity.java` · CREADO · líneas 32–36 de 85

```java
    // ------------------------------------------------------------------ Barra superior
    private void configurarBarra() {
        Pantalla.configurarBarra(this, R.id.barraCheckBox);
    }

```

---

## 24. CASILLA PRINCIPAL Y TEMAS

Patrón padre-hijos de Checkbox.md: el padre queda «indeterminate if only some of the children are selected». `MaterialCheckBox` expone `STATE_UNCHECKED`, `STATE_CHECKED` y `STATE_INDETERMINATE` (verificado con javap) y `setCheckedState()`.

`actualizarTemas()` cuenta las casillas marcadas y fija el estado del padre; al tocar el padre, `addOnCheckedStateChangedListener` marca o desmarca todas. La bandera `sincronizando` evita un ciclo infinito: sin ella, cambiar a los hijos notificaría al padre, que volvería a cambiar a los hijos.

`app/src/main/res/layout/activity_checkbox.xml` · CREADO · líneas 23–71 de 90

```xml
    <!-- =========================================================
         12. CASILLA PRINCIPAL Y TEMAS
         ========================================================= -->
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="16dp"
        android:text="@string/cb_pregunta"
        android:textAppearance="?attr/textAppearanceTitleMedium" />

    <CheckBox
        android:id="@+id/cbTodos"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="16dp"
        android:text="@string/cb_todos" />

    <CheckBox
        android:id="@+id/cbLayouts"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginStart="48dp"
        android:checked="true"
        android:text="@string/cb_layouts" />

    <CheckBox
        android:id="@+id/cbComponentes"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginStart="48dp"
        android:text="@string/cb_componentes" />

    <CheckBox
        android:id="@+id/cbNavegacion"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginStart="48dp"
        android:text="@string/cb_navegacion" />

    <TextView
        android:id="@+id/tvTemas"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_margin="16dp"
        android:background="?attr/colorSecondaryContainer"
        android:padding="12dp"
        android:textAppearance="?attr/textAppearanceBodyMedium"
        android:textColor="?attr/colorOnSecondaryContainer" />

```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/CheckBoxActivity.java` · CREADO · líneas 37–70 de 85

```java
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

```

<p align="center">
  <img src="docs/img/s12_casilla_principal_temas.png" width="360" alt="Figura 11. Captura real: izquierda, casilla principal indeterminada (1 de 3); derecha, todas marcadas (3 de 3).">
  <br><em>Figura 11. Captura real: izquierda, casilla principal indeterminada (1 de 3); derecha, todas marcadas (3 de 3).</em>
</p>

---

## 25. REGLAMENTO Y VALIDACIÓN

Material 3 añade el **estado de error** a la casilla: `setErrorShown(true)` activa `app:state_error` y el selector `m3_checkbox_button_tint` pinta la casilla con `?attr/colorError` (macro verificada). `app:errorAccessibilityLabel` es el texto que anuncia TalkBack mientras el error está visible.

**Caso de aplicación:** aceptar términos antes de continuar. Al marcar la casilla el error se limpia en el listener; al pulsar «Inscribirme» un `Snackbar` confirma o recuerda la condición.

`app/src/main/res/layout/activity_checkbox.xml` · CREADO · líneas 72–90 de 90

```xml
    <!-- =========================================================
         13. REGLAMENTO Y VALIDACIÓN
         ========================================================= -->
    <CheckBox
        android:id="@+id/cbReglamento"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginHorizontal="16dp"
        android:text="@string/cb_reglamento"
        app:errorAccessibilityLabel="@string/cb_error" />

    <Button
        android:id="@+id/btnInscribir"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="end"
        android:layout_marginHorizontal="16dp"
        android:text="@string/btn_inscribir" />
</LinearLayout>
```

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/CheckBoxActivity.java` · CREADO · líneas 71–85 de 85

```java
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
```

<p align="center">
  <img src="docs/img/s13_reglamento_validacion.png" width="360" alt="Figura 12. Captura real: izquierda, casilla en estado de error (colorError); derecha, casilla marcada e inscripción registrada.">
  <br><em>Figura 12. Captura real: izquierda, casilla en estado de error (colorError); derecha, casilla marcada e inscripción registrada.</em>
</p>

---

## 26. La Activity: CheckBoxActivity.java

`AppCompatActivity` usa el inflador Material del tema. `onCreate()` infla el layout con `setContentView()` (el color dinámico ya se aplicó en `onActivityPreCreated`) y engancha los listeners de cada componente.

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/CheckBoxActivity.java` · CREADO · líneas 1–31 de 85

```java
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

```

---

## 27. Recursos y clases de la práctica

`Pantalla` reúne el código que repetían las cuatro Activities: el ajuste **edge-to-edge** (el contenido no queda debajo de las barras del sistema) y la flecha de regreso de la barra. `strings.xml` concentra los textos; `ic_evento.xml` es el icono del chip de asistencia, sin colores fijos.

Archivos creados o modificados que completan la práctica. Los recursos de color usan roles del tema (`?attr/…`) para adaptarse al modo oscuro y a Material You.

`app/src/main/java/mx/edu/tesoem/g7s12/p_chips_rbutton_chbox/Pantalla.java` · CREADO · completo, 34 líneas

```java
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
```

`app/src/main/res/drawable/ic_evento.xml` · CREADO · completo, 11 líneas

```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Icono de calendario (24 dp). El color lo pone el chip con su tinte (rol del tema). -->
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="24dp"
    android:height="24dp"
    android:viewportWidth="24"
    android:viewportHeight="24">
    <path
        android:fillColor="?attr/colorControlNormal"
        android:pathData="M19,4h-1V2h-2v2H8V2H6v2H5C3.9,4 3,4.9 3,6v14c0,1.1 0.9,2 2,2h14c1.1,0 2,-0.9 2,-2V6C21,4.9 20.1,4 19,4zM19,20H5V10h14V20z" />
</vector>
```

<details>
<summary><code>app/src/main/res/values/strings.xml</code> · MODIFICADO · completo, 70 líneas</summary>

```xml
<resources>
    <string name="app_name">Chips, Radio y CheckBox</string>
    <string name="regresar">Regresar al menú</string>
    <string name="ninguno">ninguno</string>

    <!-- =========================================================
         PANTALLA PRINCIPAL
         ========================================================= -->
    <string name="titulo_practica">Práctica de CheckButton, RadioButton y Chips</string>
    <string name="subtitulo_practica">Material Design 3 y Material You · Elige un componente</string>
    <string name="btn_chips">Chips</string>
    <string name="btn_radio">RadioButton</string>
    <string name="btn_checkbox">CheckBox</string>

    <!-- =========================================================
         CHIPS
         ========================================================= -->
    <string name="chips_filtro">Filtro · selección múltiple: ¿qué dominas?</string>
    <string name="chip_java">Java</string>
    <string name="chip_xml">XML</string>
    <string name="chip_gradle">Gradle</string>
    <string name="chip_sql">SQL</string>
    <string name="chips_turno">Selección única obligatoria: turno</string>
    <string name="chip_matutino">Matutino</string>
    <string name="chip_vespertino">Vespertino</string>
    <string name="chip_mixto">Mixto</string>
    <string name="chips_entrada">Entrada: escribe una etiqueta</string>
    <string name="btn_agregar">Agregar chip</string>
    <string name="error_etiqueta">Escribe un texto antes de agregar</string>
    <string name="chips_asistencia">Asistencia y sugerencias</string>
    <string name="chip_asistencia">Agendar práctica</string>
    <string name="chip_sug_android">Android</string>
    <string name="chip_sug_material">Material You</string>
    <string name="res_inicial">Interactúa con los chips para ver el resultado aquí.</string>
    <string name="res_filtro">Filtros activos: %1$s</string>
    <string name="res_turno">Turno elegido: %1$s</string>
    <string name="res_agregada">Etiqueta agregada: %1$s</string>
    <string name="res_quitada">Etiqueta eliminada: %1$s</string>
    <string name="res_asistencia">Acción de asistencia: práctica agendada</string>
    <string name="res_sugerencia">Sugerencia copiada al campo: %1$s</string>

    <!-- =========================================================
         RADIOBUTTON
         ========================================================= -->
    <string name="radio_pregunta">¿En qué modalidad tomas la clase?</string>
    <string name="radio_presencial">Presencial</string>
    <string name="radio_en_linea">En línea</string>
    <string name="radio_hibrida">Híbrida</string>
    <string name="radio_sabatina">Sabatina (sin cupo)</string>
    <string name="radio_sin_seleccion">Sin modalidad seleccionada</string>
    <string name="radio_seleccion">Modalidad seleccionada: %1$s</string>
    <string name="radio_error">Elige una modalidad antes de confirmar</string>
    <string name="radio_confirmada">Inscripción en modalidad %1$s</string>
    <string name="btn_limpiar">Limpiar</string>
    <string name="btn_confirmar">Confirmar</string>

    <!-- =========================================================
         CHECKBOX
         ========================================================= -->
    <string name="cb_pregunta">Temas que quieres reforzar</string>
    <string name="cb_todos">Todos los temas</string>
    <string name="cb_layouts">Layouts</string>
    <string name="cb_componentes">Componentes Material</string>
    <string name="cb_navegacion">Navegación entre Activities</string>
    <string name="cb_contador">Temas seleccionados: %1$d de %2$d</string>
    <string name="cb_reglamento">Acepto el reglamento del laboratorio</string>
    <string name="cb_error">Debes aceptar el reglamento</string>
    <string name="cb_inscrito">Inscripción registrada</string>
    <string name="btn_inscribir">Inscribirme</string>
</resources>
```

</details>

`gradle/libs.versions.toml` · MODIFICADO · completo, 22 líneas

```toml
[versions]
agp = "9.5.3"
junit = "4.13.2"
junitVersion = "1.1.5"
espressoCore = "3.5.1"
appcompat = "1.6.1"
material = "1.14.0"
activityKtx = "1.13.0"
constraintlayout = "2.1.4"

[libraries]
junit = { group = "junit", name = "junit", version.ref = "junit" }
ext-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
appcompat = { group = "androidx.appcompat", name = "appcompat", version.ref = "appcompat" }
material = { group = "com.google.android.material", name = "material", version.ref = "material" }
activity-ktx = { group = "androidx.activity", name = "activity-ktx", version.ref = "activityKtx" }
constraintlayout = { group = "androidx.constraintlayout", name = "constraintlayout", version.ref = "constraintlayout" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }

```

---

## 28. Compilación con Gradle

La tarea `assembleDebug` compila el código Java, enlaza los recursos con AAPT2, convierte el bytecode a DEX y firma el APK con la llave de depuración.

```bash
$ ./gradlew assembleDebug | tail -n 3
BUILD SUCCESSFUL in 1s
33 actionable tasks: 33 up-to-date
Configuration cache entry reused.
$ ls -la app/build/outputs/apk/debug/
total 15372
drwxr-xr-x. 1 moko moko       66 nov 25 12:39 .
drwxr-xr-x. 1 moko moko       10 nov 25 12:39 ..
-rw-r--r--. 1 moko moko 15734258 nov 25 12:42 app-debug.apk
-rw-r--r--. 1 moko moko      423 nov 25 12:42 output-metadata.json
```

| Comando / parámetro | Significado |
|---|---|
| `./gradlew assembleDebug` | Construye la variante debug; el APK queda en `app/build/outputs/apk/debug/app-debug.apk`. |
| `ls -la <carpeta>` | Lista en formato largo (`-l`) incluyendo ocultos (`-a`); confirma que el APK existe y su tamaño. |
| `\| tail -n 3` | Tubería: envía la salida de Gradle a `tail`, que muestra solo las 3 últimas líneas (resultado de la compilación) en lugar de la lista de tareas. |

---

## 29. Prueba en el emulador

**ADB** (Android Debug Bridge) comunica el equipo con el dispositivo. Se comprueba que el emulador terminó de arrancar, se instala el APK y se inicia la Activity en frío; el búfer de fallos vacío confirma que no hubo cierres inesperados.

```bash
$ adb devices
List of devices attached
emulator-5554    device
$ adb shell getprop sys.boot_completed
1
$ adb shell getprop ro.build.version.release
15
$ adb shell getprop ro.build.version.sdk
35
```

```bash
$ adb install -r app/build/outputs/apk/debug/app-debug.apk
Performing Streamed Install
Success
```

```bash
$ adb shell am force-stop mx.edu.tesoem.g7s12.p_chips_rbutton_chbox
$ adb shell am start -W -n mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity
Starting: Intent { cmp=mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity }
Status: ok
LaunchState: COLD
Activity: mx.edu.tesoem.g7s12.p_chips_rbutton_chbox/.MainActivity
TotalTime: 724
WaitTime: 727
Complete
$ adb logcat -d -b crash
```

| Comando / parámetro | Significado |
|---|---|
| `adb devices` | Lista dispositivos; el estado `device` indica que acepta comandos. |
| `adb shell getprop <propiedad>` | `sys.boot_completed` vale 1 al terminar el arranque; `ro.build.version.release` y `ro.build.version.sdk` dan la versión y el nivel de API. |
| `adb install -r` | Instala el APK; `-r` reemplaza la app conservando sus datos. |
| `am force-stop` / `am start -W -n paquete/.Clase` | Detiene el proceso e inicia la Activity esperando a que abra; `LaunchState: COLD` indica arranque en frío. |
| `adb logcat -d -b crash` | Vuelca el búfer de fallos; sin salida = sin cierres inesperados. |

#### Modo oscuro

Con un tema `DayNight`, al activar el modo oscuro Android toma los recursos de `values-night` y todos los roles de color cambian a su variante oscura sin otro layout:

```bash
$ adb shell cmd uimode night yes
Night mode: yes
$ adb exec-out screencap -p > manuales/capturas/modo_oscuro.png
$ adb shell cmd uimode night no
Night mode: no
```

<p align="center">
  <img src="docs/img/modo_oscuro.png" width="170" alt="Figura 13. Captura real en modo oscuro: mismos roles de color, valores oscuros del tema.">
  <br><em>Figura 13. Captura real en modo oscuro: mismos roles de color, valores oscuros del tema.</em>
</p>

#### Errores comunes y su solución

| Síntoma | Causa | Solución |
|---|---|---|
| `ClassCastException` al leer un chip con `getChildAt()` | El grupo contiene una vista que no es `Chip`. | En un `ChipGroup` colocar solo `Chip`; los títulos van fuera del grupo. |
| La casilla principal parpadea o hay `StackOverflowError` | Los listeners de padre e hijos se llaman entre sí. | Usar una bandera (`sincronizando`) mientras se cambian los estados por código. |
| Se pueden desmarcar todos los chips del turno | Falta `app:selectionRequired="true"`. | Agregar el atributo al `ChipGroup` con `singleSelection`. |
| El icono del assist chip sale negro en modo oscuro | El vector tiene un color fijo. | Usar `?attr/colorControlNormal` o un rol del tema en `fillColor`. |
| `IllegalArgumentException: The style on this component requires your app theme to be Theme.MaterialComponents (or a descendant)` | El tema de la app no es Material. | Heredar de `Theme.Material3.*`. |
| `AAPT: error: resource style/X ... not found` | Estilo con punto en el nombre (`X.Algo`) sin `parent`: hereda de un estilo inexistente. | Agregar `parent=""` o crear el estilo padre. |
| `<Button>` se ve como botón clásico | La Activity no hereda de `AppCompatActivity`. | Heredar de `AppCompatActivity`. |

---

## Conclusiones

CheckBox, RadioButton y Chip son `CompoundButton`: los tres guardan un estado marcado y lo notifican con un listener. La diferencia está en la **intención**: el CheckBox permite varias elecciones independientes, el RadioButton una sola dentro de un `RadioGroup` y el Chip ofrece ambas formas, más la creación de etiquetas y acciones compactas, gracias al `ChipGroup`.

Material 3 aporta estados que antes había que programar: el estado **indeterminado** y el de **error** del CheckBox, `selectionRequired` y `checkedChip` del ChipGroup y los cuatro estilos de chip. Ninguno usa colores fijos: todos leen roles del tema (`colorPrimary`, `colorSecondaryContainer`, `colorError`), por eso la misma APK cambió de paleta con Material You y se adaptó al modo oscuro sin recompilar.

Material Design 3 se activó con tres piezas (dependencia, tema `Theme.Material3.*` y `AppCompatActivity`) y Material You con `DynamicColors` en la clase `Application`. Al usar roles de color del tema en lugar de colores fijos, la misma interfaz se adapta al modo oscuro y a la paleta del sistema sin recompilar.

El flujo de terminal (Gradle, ADB y screencap) permite compilar, probar y documentar la aplicación de forma reproducible; las salidas de este manual se registraron al ejecutar los comandos.

---

## Preguntas de reflexión

1. ¿Qué control usarías para elegir el turno de un alumno: RadioButton o chips con selección única? Justifica según el espacio disponible y el número de opciones.
2. ¿Por qué la casilla «Todos los temas» necesita un tercer estado y no basta con marcado y sin marcar?
3. ¿Qué diferencia hay entre `setOnCheckedStateChangeListener` del `ChipGroup` y `setOnCheckedChangeListener` de cada `Chip`?
4. ¿Qué ventaja tiene inflar `item_chip_entrada.xml` frente a crear el chip con `new Chip(this)`?
5. ¿Cuáles son las tres piezas que activan Material 3 y qué falla si falta cada una?
6. ¿Por qué `DynamicColors` se llama en la clase `Application` y no después de `setContentView()`?
7. ¿Qué ventaja tiene `?attr/colorPrimaryContainer` frente a un color hexadecimal fijo?
8. ¿Qué diferencia hay entre aplicar `style` y aplicar `android:theme` a un contenedor con varios botones?

---

## Retos de mejora

1. Agrega un chip de filtro «Limpiar filtros» que llame a `clearCheck()` del `ChipGroup` y observa cómo se notifica el cambio.
2. Guarda los temas marcados con `onSaveInstanceState()` y comprueba que sobreviven a la rotación de pantalla.
3. Cambia los chips de sugerencia por su variante `Widget.Material3.Chip.Suggestion.Elevated` y compara su elevación.
4. Sobrescribe `materialButtonStyle` en el tema para que todos los botones sin `style` sean tonales y explica qué cambia.
5. Aplica `android:theme="@style/ThemeOverlay.Material3.Dark"` a un contenedor y describe por qué afecta a sus hijos.
6. Usa `DynamicColorsOptions` con `setPrecondition` para activar el color dinámico solo si una preferencia del usuario lo permite.
