# SpeedFast - DOO II Semana 7
Actividad: Conectando aplicaciones Java con bases de datos mediante JDBC.

Aplicación Java con interfaz gráfica (Swing) conectada a MySQL (MAMP) usando JDBC.  
Se implementa el patrón DAO y consultas seguras con PreparedStatement.

## Funcionalidades
- Registrar pedidos en MySQL (tabla `pedido`)
- Listar pedidos desde MySQL y mostrarlos en JTable
- Listar repartidores desde MySQL (tabla `repartidor`) y cargarlos en JComboBox
- Registrar entregas (tabla `entrega`) asociando pedido + repartidor
- Actualizar estado del pedido a `EN_REPARTO` al registrar una entrega

## Tecnologías
- Java 21
- Maven
- JDBC
- MySQL (MAMP)
- Swing (JFrame, JTable, JComboBox)

## Base de datos
Nombre: `speedfast_db`

Tablas:
- `repartidor(id, nombre)`
- `pedido(id, direccion, tipo, estado)`
- `entrega(id, id_pedido, id_repartidor, fecha, hora)` con FK a `pedido` y `repartidor`

## Configuración local (MAMP)
- MySQL Port: `8889`
- Usuario: `root`
- Password: `root`
- URL JDBC:
    - `jdbc:mysql://localhost:8889/speedfast_db`

## Ejecución
Ejecutar:
- `org.example.Main`

Se abrirá la ventana Swing para:
- agregar pedidos
- cargar pedidos
- seleccionar repartidor
- registrar entrega

## Autor
Manola Valenzuela