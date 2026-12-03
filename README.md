# CHEKEATE

<p align="center">
  <img src="PPropuesta/ICONO.png" alt="Icono CHEKEATE" width="120" />
</p>

**CHEKEATE** es una aplicación Android de seguimiento médico personal diseñada para facilitar el trabajo de tu médico llevando el registro diario de tres métricas clave de salud: **presión arterial** (`mmHg`), **nivel de azúcar** (`mg/dL`) y **nivel de oxígeno** (`%`).

## Funcionamiento general

- **Splash Screen y OnBoarding:** Al iniciar muestra el icono de la app en el Splash Screen. La primera vez presenta un OnBoarding de 3 paneles (con animación Lottie `.json` en el último paso) y guarda en **DataStore** que la bienvenida ya fue completada.
- **Inicio:** Consulta en **Room** si existe un registro con la fecha actual; si no hay datos muestra `~` en los indicadores. El botón verde siempre permite agregar un nuevo registro y el botón gris abre el historial.
- **Historial:** Muestra en una cabecera fija (`stickyHeader`) el promedio histórico de las tres métricas obtenido mediante consultas `AVG` en Room (o `~` si no hay datos) y debajo el listado de registros ordenados del más reciente al más antiguo para entrar a editarlos.
- **Nuevo / Edición:** Dos rutas independientes en Navigation Compose (`Nuevo` y `Editar/{id}`). En creación la fecha inicia en el día actual con selector de calendario y validación estricta de campos obligatorios y rangos:
  - **Presión arterial:** Sistólica `50–300 mmHg` / Diastólica `30–200 mmHg`
  - **Nivel de azúcar (glucosa):** `20–600 mg/dL`
  - **Nivel de oxígeno:** `0–100 %`
  - **Fecha única:** todos los campos son `NOT NULL` y no se permiten dos registros en la misma fecha. En edición, la fecha queda fija en el título y permite actualizar o eliminar el registro.

## Arquitectura y herramientas

Implementada con **Jetpack Compose** (estética Microsoft Metro en tema claro) bajo arquitectura **MVVM**: `Room` + `Dagger Hilt` + `DataStore Preferences` + `Navigation Compose` + `Lottie Compose` + `Accompanist Pager` + `AndroidX Core SplashScreen`.

## Diseños

### OnBoarding (3 pasos)
![OnBoarding en tres pasos](PPropuesta/disenos/propuesta_onboarding.png)

### Pantallas principales (Inicio, Historial, Nuevo y Edición)
![Pantallas principales](PPropuesta/disenos/pantallas.png)

### Esquema de base de datos (`datos`)
![Esquema de base de datos](PPropuesta/disenos/esquemadb.png)

---

Consulta también [NOTAS_COMPATIBILIDAD.md](NOTAS_COMPATIBILIDAD.md) para ver los detalles de compatibilidad de `accompanist-pager:0.15.0` y versiones de Gradle.
