# Bitácora de desarrollo – PomoStudy (Hito 1)

> ⚠️ Plantilla: reemplaza el contenido de cada entrada con **lo que realmente te pasó**
> (fecha real, avance real, dificultad real). Mínimo 3 entradas. Los textos entre
> corchetes son solo ejemplos de cómo redactar.

## Entrada 1
- **Fecha:** [dd/mm/2026]
- **Qué se avanzó:** [Creé el proyecto en Android Studio, la estructura de paquetes model, view y controller y la pantalla de inicio.]
- **Dificultad:** [La Activity no abría y la app se cerraba.]
- **Cómo se resolvió:** [Faltaba declararla en el AndroidManifest.xml con el nombre completo del paquete (.controller.NombreActivity).]

## Entrada 2
- **Fecha:** [dd/mm/2026]
- **Qué se avanzó:** [Formularios con Spinner, RadioGroup, CheckBox, SeekBar y Switch, con validación de campos vacíos.]
- **Dificultad:** [Error al convertir un campo vacío a número.]
- **Cómo se resolvió:** [Validé con isEmpty() antes de usar Integer.parseInt.]

## Entrada 3
- **Fecha:** [dd/mm/2026]
- **Qué se avanzó:** [RecyclerView con Adapter, ViewHolder y clic en cada elemento que abre el detalle con putExtra.]
- **Dificultad:** [El detalle mostraba datos de otro elemento / no se veía la lista.]
- **Cómo se resolvió:** [Corregí la clave del putExtra y agregué el LayoutManager.]
