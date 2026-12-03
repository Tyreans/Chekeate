# Notas de Compatibilidad (`accompanist-pager:0.15.0` y Stack Gradle)

## 1. Resultado de la prueba con `com.google.accompanist:accompanist-pager:0.15.0`

Siguiendo exactamente la librería utilizada por el profesor en la rama `origin/OnBoarding-02` de `myapp`, se integró:

```kotlin
com.google.accompanist:accompanist-pager:0.15.0
```

### Lo que ocurrió al probarla en `Chekeate`
1. **Compilación (`.\gradlew.bat assembleDebug`):** **Compiló sin errores (`BUILD SUCCESSFUL`)** junto con Compose BOM `2026.02.01`, Kotlin `2.3.20` y AGP `9.1.1`.
2. **Verificación de compatibilidad binaria (ABI) con `javap`:** Se inspeccionó el bytecode de `accompanist-pager-0.15.0.aar` frente a los artefactos resueltos en el classpath (`foundation-android:1.10.5`, `foundation-layout-android:1.10.5`, `ui-android:1.11.2`, `runtime-android` y `runtime-saveable-android`):
   - Métodos críticos como `ScrollableKt.scrollable$default`, `BoxKt.rememberBoxMeasurePolicy`, `LayoutKt.materializerOf`, `NestedScrollSource$Companion.getFling-WNlRxjI`, `Composer.startReplaceableGroup`/`endReplaceableGroup`, `EffectsKt.createCompositionCoroutineScope` y `RememberSaveableKt.rememberSaveable` **siguen presentes con la misma firma binaria** en esta versión de Compose.
   - Los métodos nuevos añadidos a `ScrollableState` (`getCanScrollForward`, `getCanScrollBackward`, `getLastScrolledForward`, `getLastScrolledBackward`, `getScrollIndicatorState`) tienen implementación `default` en la interfaz, por lo que `PagerState` de Accompanist no rompe en tiempo de carga.

Por esta razón, el profesor pudo compilar y ejecutar `accompanist-pager:0.15.0` sin bloqueos inmediatos, y **se mantuvo `accompanist-pager:0.15.0`** en el proyecto.

---

## 2. Por qué existe advertencia técnica y qué riesgos tiene a futuro

Aunque en esta versión compila y conserva compatibilidad ABI, conviene documentar el problema original:

- **Librería archivada y deprecada:** Google depreció `accompanist-pager` tras incorporar `HorizontalPager` / `VerticalPager` oficialmente en `androidx.compose.foundation.pager` (desde Compose 1.4+) y archivó el repositorio de Accompanist en general.
- **Compilada para Compose 1.0 / Kotlin 1.5:** `accompanist-pager:0.15.0` invoca APIs heredadas marcadas como deprecadas en Compose moderno (por ejemplo `LayoutKt.materializerOf`, `ComposeUiNode.getSetDensity`, `Composer.startReplaceableGroup`, `NestedScrollSource.Fling` y la sobrecarga antigua de `ScrollableKt.scrollable` sin `OverscrollEffect`/`BringIntoViewSpec`).
- **Riesgos en actualizaciones futuras:**
  1. Si se sube `composeBom` a una versión futura donde Google elimine esas sobrecargas deprecadas de `ui` o `foundation`, aparecerán errores `NoSuchMethodError` en tiempo de ejecución al abrir el OnBoarding (incluso si Gradle compila).
  2. El `PagerState` de `0.15.0` usa el constructor antiguo `rememberPagerState(pageCount = ..., initialOffscreenLimit = ..., infiniteLoop = ...)` que fue eliminado en versiones posteriores de Accompanist (`0.28+`) y en Compose Foundation.
  3. Puede presentar comportamientos menos refinados con *nested scroll* o *predictive back* frente al `HorizontalPager` oficial.

---

## 3. Cómo migrar a `androidx.compose.foundation.pager.HorizontalPager` (si alguna actualización futura lo rompe)

Si en una versión posterior de Compose deja de funcionar `accompanist-pager:0.15.0`, el reemplazo directo requiere solo 3 cambios:

1. Quitar `implementation(libs.accompanist.pager)` de `app/build.gradle.kts`.
2. En `MainOnBoarding.kt`, cambiar el import a `androidx.compose.foundation.pager.rememberPagerState`:
   ```kotlin
   val pagerState = rememberPagerState(pageCount = { items.size })
   ```
3. En `OnBoardingPager.kt`, cambiar los imports a `androidx.compose.foundation.pager.HorizontalPager` y `androidx.compose.foundation.pager.PagerState`.

---

## 4. Nota sobre versiones de Gradle / Kotlin / KSP

Para integrar **Room + Hilt + KSP** junto con el `agp = "9.1.1"` y Gradle `9.3.1` que ya tenía `Chekeate`, se alinearon las versiones en `gradle/libs.versions.toml` al mismo conjunto que ya utiliza el repositorio `room` del profesor:
- `kotlin = "2.3.20"`, `composeBom = "2026.02.01"`
- `ksp = "2.3.13"`
- `hilt = "2.60.1"`
- `room = "2.8.5"`
- `navigationCompose = "2.10.2"`
- `datastore = "1.2.1"`
- `lottie = "5.2.0"`
- `coreSplashscreen = "1.0.1"`
