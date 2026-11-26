# Parcial programacion - LabLibre — Variante 2
Estudiante: Samuel Londoño Mayorga

Java 17 o superior, Swing, Maven y MySQL/MariaDB mediante JDBC. Se utiliza XAMPP para iniciar el servidor y phpMyAdmin para importar y administrar la base de datos `lablibre` (una tabla).

## Configurar XAMPP y conectar la base de datos
1. Instalar XAMPP y abrir XAMPP Control Panel.
2. Pulsar Start en MySQL y Apache (Apache se necesita para phpMyAdmin).
3. Abrir http://localhost/phpmyadmin/ en el navegador.
4. Ir a Importar, seleccionar `esquema.sql` de la carpeta principal del proyecto y pulsar Importar. El script crea la base `lablibre` y la tabla `prestamos`.
5. Comprobar que la base aparezca en el panel izquierdo.
6. La conexión se configura en `src/main/java/persistencia/Conexion.java`: localhost, puerto 3306, base lablibre, usuario root y contraseña vacía (configuración local habitual de XAMPP). Si su instalación usa otros datos, modificarlos allí.
7. Mantener MySQL iniciado en XAMPP cada vez que se use LabLibre. Apache solo es necesario para acceder a phpMyAdmin.

## Ejecutar
Abrir la carpeta que contiene `pom.xml` en VS Code con Java 17 o superior y Maven instalados. Maven descarga MySQL Connector/J al compilar por primera vez. Ejecutar en la terminal:

```cmd
mvn clean compile exec:java
```

También puede abrir `src/main/java/Main.java` y pulsar Run Java una vez que VS Code haya cargado las dependencias Maven. Si no conecta, revisar XAMPP, el puerto, las credenciales y la importación del script. Los registros de la antigua base SQLite no se migran automáticamente.

## Uso
Limpiar limpia el formulario. Introducir fechas AAAA-MM-DD. Dejar devolución vacía para préstamos activos. Elegir política y guardar. Seleccionar una fila para editar o devolver un material. Eliminar requiere confirmación. Las consultas están abajo. El seguro es independiente de las multas. Los préstamos activos no tienen multa cobrada; la consulta de vencidos muestra sus días de retraso. La política se guarda por préstamo y puede modificarse al editar.

## Casos esperados
| Caso | Seguro | Multa base | Multa final |
|---|---:|---:|---:|
| LIB-01 normal | 0 | 4000 | 4000 |
| POR-07 docente | 64000 | 30000 | 15000 |
| KIT-03 exámenes | 2000 | 48000 | 96000 |
| LIB-02 | 0 | 0 | 0 |

Los casos de plazo excedido, material activo duplicado y faltantes superiores al total deben mostrar error. Para probar duplicidad, registrar primero un préstamo sin devolución. Cerrar y abrir para verificar persistencia.

## Diseño
- Strategy: `Politica` y sus tres implementaciones, seleccionadas en ejecución.
- Factory Method: `CreadorPrestamo` declara el método de creación, y `CreadorLibro`, `CreadorPortatil` y `CreadorKit` lo implementan. Se usa al registrar y al reconstruir desde JDBC. `CreadoresPrestamo` selecciona un creador del registro.
- DAO: `PrestamoDAO` y `PrestamoJDBC`.
- `Asegurable` solo se implementa en portátil y kit. `DatosMaterial` adapta campos específicos a la tabla SQL y al formulario; los valores no aplicables se guardan como cero para almacenar los datos en una sola tabla. `Seguros` comprueba la capacidad Asegurable y delega el cálculo; no calcula tarifas según el tipo concreto.

## Editar la ventana con NetBeans
Abrir la carpeta que contiene `pom.xml` como proyecto Maven en Apache NetBeans. En Source Packages > vista, abrir `Ventana.java` y seleccionar Design (Diseño). `Ventana.form` contiene los componentes y su distribución; mantener ambos archivos juntos. La lógica de eventos está en el constructor y los métodos fuera de `initComponents()`. En VS Code se puede compilar y ejecutar la aplicación, pero no editar visualmente el formulario con el diseñador de NetBeans.
