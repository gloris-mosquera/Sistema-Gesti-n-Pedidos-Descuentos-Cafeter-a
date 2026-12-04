package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {
    private static final String URL = "jdbc:sqlite:database/cafeteria.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void inicializar() throws SQLException {
        try (Connection conexion = conectar();
             Statement stmt = conexion.createStatement()) {
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS pedidos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    subtotal REAL NOT NULL,
                    descuento REAL NOT NULL,
                    total REAL NOT NULL,
                    fecha DATETIME DEFAULT CURRENT_TIMESTAMP
                )
                """);
        }
    }
}
