# Sistema de Gestión de Descuentos - Cafetería

Aplicación de escritorio en Java 17 que calcula descuentos sobre pedidos y almacena los resultados en SQLite.

## Requisitos
- JDK 17
- Visual Studio Code con Extension Pack for Java
- Controlador JDBC de SQLite (`sqlite-jdbc`)

## Configuración en VS Code
1. Descomprima el proyecto y abra la carpeta `SistemaCafeteria` en VS Code.
2. Descargue el controlador SQLite JDBC desde la página oficial de Xerial: https://github.com/xerial/sqlite-jdbc/releases
3. Cree la carpeta `lib` y copie allí el archivo `.jar`.
4. En VS Code, abra **Java Projects** > **Referenced Libraries** y agregue `lib/sqlite-jdbc-*.jar` (o configure el classpath de Java).
5. Ejecute `src/Main.java`. La aplicación crea `database/cafeteria.db` y la tabla `pedidos`.

## Regla de descuento
La guía propone como ejemplo: si el subtotal es mayor a $10, se aplica 15%; de lo contrario, 0%. La regla está implementada mediante `@FunctionalInterface` y una expresión lambda en `CalculadoraDescuento`.

**Nota:** Si el ejercicio interpreta los $10 como 10.000 pesos colombianos, cambie el umbral `10.0` por `10000.0` en `CalculadoraDescuento.java` y en el mensaje de la interfaz. Confirme la unidad monetaria con el docente.

## Estructura
- `modelo`: Producto, Bebida y Comida (herencia y polimorfismo).
- `logica`: ReglaDescuento y CalculadoraDescuento (programación funcional).
- `persistencia`: conexión JDBC y DAO para guardar pedidos.
- `vista`: interfaz Swing.
- `Main.java`: punto de entrada.

## Git sugerido
Realice commits reales después de cada avance:
1. `Inicializa estructura y modelo POO`
2. `Implementa calculadora funcional de descuentos`
3. `Agrega interfaz Swing y persistencia SQLite`

No marque como completadas pruebas o capturas hasta ejecutarlas realmente.
