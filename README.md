# PomoStudy 📚🍅

Aplicación móvil Android (Java) que ayuda a los estudiantes a organizar su tiempo de
estudio: registrar asignaturas o proyectos, definir metas y planificar sesiones con la
técnica Pomodoro.

**Curso:** Desarrollo de Aplicaciones Móviles · Universidad de Huánuco
**Alumno:** Valles Solórzano Enrique Gonzalo · **Ciclo:** IX · **Aula:** A
**Docente:** Omar Sulca · **Entrega:** Hito 1 – Interfaces de usuario y navegación entre Activities

> Alcance del Hito 1: solo interfaz y navegación. No hay base de datos ni servicios web
> (se incorporan en los hitos siguientes). Los datos de la lista son de ejemplo.

## Pantallas (Activities)

| Activity | Rol |
|----------|-----|
| `MainActivity` | Inicio + menú de opciones |
| `RegistroAsignaturaActivity` | Formulario 1: registrar asignatura/proyecto |
| `AsignaturasActivity` | Lista con RecyclerView |
| `DetalleAsignaturaActivity` | Detalle del elemento tocado en la lista |
| `PlanificarSesionActivity` | Formulario 2: planificar sesión Pomodoro |
| `ResumenSesionActivity` | Muestra los datos enviados con `putExtra` |

## Arquitectura MVC (`com.udh.pomostudy`)

- `model/`: `Asignatura` (clase del dominio) y `DatosEjemplo` (lista de ejemplo).
- `view/`: `AsignaturaAdapter` (Adapter + ViewHolder). Los layouts XML están en `res/layout`.
- `controller/`: las 6 Activities (eventos y navegación).

## Capturas

| Inicio | Menú |
|--------|------|
| ![Inicio](evidencias/capturas/01_inicio.png) | ![Menú](evidencias/capturas/02_menu_desplegado.png) |

| Registro | Validación |
|----------|------------|
| ![Registro](evidencias/capturas/03_registro_asignatura.png) | ![Validación](evidencias/capturas/04_registro_validacion.png) |

| Lista (RecyclerView) | Detalle |
|----------------------|---------|
| ![Lista](evidencias/capturas/05_lista_asignaturas.png) | ![Detalle](evidencias/capturas/06_detalle_asignatura.png) |

| Planificar sesión | Resumen |
|-------------------|---------|
| ![Planificar](evidencias/capturas/07_planificar_sesion.png) | ![Resumen](evidencias/capturas/08_resumen_sesion.png) |

## Cómo ejecutar

1. Abrir la carpeta del proyecto con Android Studio (File → Open).
2. Esperar el *Sync* de Gradle (instalar el SDK Platform 34 si lo solicita).
3. Ejecutar en un emulador o celular con Android 7.0 (API 24) o superior.

## Evidencias

- Bitácora de desarrollo: [`BITACORA.md`](BITACORA.md)
- Capturas: carpeta [`evidencias/capturas`](evidencias/capturas)
- Video de demostración: se adjunta en el classroom.
