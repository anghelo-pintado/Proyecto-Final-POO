# Sistema de Gestión de Asignaciones de Empleados

Proyecto Final del Curso Programación Orientado a Objetos (POO) para la gestión de Áreas, Empleados, Puestos y Asignaciones. La aplicación UI Swing arranca en la clase principal definida en el proyecto: [`presentacion.FrmLogin`](src/presentacion/FrmLogin.java).

Requisitos

- JDK 17 (configurado en el proyecto).
- Ant / NetBeans (el proyecto incluye build scripts generados por NetBeans).

Estructura principal

- Código fuente: [src/](src/)
  - Presentación (Swing): [`presentacion.FrmLogin`](src/presentacion/FrmLogin.java), [`presentacion.FrmMenu`](src/presentacion/FrmMenu.java), [`presentacion.FrmRegistrarEmpleado`](src/presentacion/FrmRegistrarEmpleado.java), [`presentacion.FrmRegistrarArea`](src/presentacion/FrmRegistrarArea.java), [`presentacion.FrmRegistrarPuesto`](src/presentacion/FrmRegistrarPuesto.java), [`presentacion.FrmAsignarEmpleado`](src/presentacion/FrmAsignarEmpleado.java).
  - Lógica de negocio: [`logica.BLEmpleado`](src/logica/BLEmpleado.java), [`logica.BLArea`](src/logica/BLArea.java), [`logica.BLPuesto`](src/logica/BLPuesto.java).
  - Acceso a datos: [`datos.DALEmpleado`](src/datos/DALEmpleado.java), [`datos.DALArea`](src/datos/DALArea.java), [`datos.DALAsignacion`](src/datos/DALAsignacion.java).
  - Entidades: [`entidades.Empleado`](src/entidades/Empleado.java), [`entidades.Persona`](src/entidades/Persona.java), [`entidades.Area`](src/entidades/Area.java), [`entidades.Puesto`](src/entidades/Puesto.java), [`entidades.Asignacion`](src/entidades/Asignacion.java), [`entidades.ConcreteFactory`](src/entidades/ConcreteFactory.java).
- Configuración del proyecto NetBeans: [nbproject/project.properties](nbproject/project.properties), [nbproject/build-impl.xml](nbproject/build-impl.xml).
- Script de build (invoca el script generado): [build.xml](build.xml).
- Manifest usado en el JAR: [manifest.mf](manifest.mf).
- Carpeta de salida de compilación: [build/](build/)
- Distribución esperada: [dist/](dist/) (vacío en este repositorio).

Cómo compilar

- Desde NetBeans: Abrir el proyecto y usar "Build".
- Desde línea de comandos (Ant):
  - Compilar: ant
  - Ejecutar: ant run
    Los targets usan [nbproject/build-impl.xml](nbproject/build-impl.xml) y [build.xml](build.xml).

Cómo ejecutar el JAR

- Si se genera el JAR en dist: `java -jar dist/ProyectoFinal.jar` (el Main-Class se configura automáticamente desde la build; propiedad en [nbproject/project.properties](nbproject/project.properties): `main.class=presentacion.FrmLogin`).

Puntos importantes

- El punto de entrada visual está en [`presentacion.FrmLogin`](src/presentacion/FrmLogin.java).
- Las capas siguen patrón simple:
  - Entidades en `src/entidades/`.
  - Lógica de negocio en `src/logica/` (BL\*).
  - Acceso a datos en `src/datos/` (DAL\*), que persiste en archivos planos (p. ej. `empleado.txt`, `area.txt`).
- Formularios .form generados por NetBeans están junto a las clases en `src/presentacion/` (por ejemplo [src/presentacion/FrmRegistrarEmpleado.form](src/presentacion/FrmRegistrarEmpleado.form)).

Notas

- No hay pruebas unitarias incluidas (carpeta `test/` vacía).
- Si trabaja con NetBeans mantenga los archivos `.form` sincronizados con las clases `.java`.

Archivos relevantes (abrir)

- [build.xml](build.xml)
- [manifest.mf](manifest.mf)
- [nbproject/project.properties](nbproject/project.properties)
- [src/presentacion/FrmLogin.java](src/presentacion/FrmLogin.java) (`presentacion.FrmLogin`)
- [src/datos/DALEmpleado.java](src/datos/DALEmpleado.java) (`datos.DALEmpleado`)
- [src/datos/DALArea.java](src/datos/DALArea.java) (`datos.DALArea`)
- [src/datos/DALAsignacion.java](src/datos/DALAsignacion.java) (`datos.DALAsignacion`)
- [src/entidades/Empleado.java](src/entidades/Empleado.java) (`entidades.Empleado`)
- [src/entidades/Persona.java](src/entidades/Persona.java) (`entidades.Persona`)
- [src/logica/BLEmpleado.java](src/logica/BLEmpleado.java) (`logica.BLEmpleado`)
