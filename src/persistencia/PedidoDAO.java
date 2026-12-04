package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PedidoDAO {
    public void guardar(double subtotal, double descuento, double total) throws SQLException {
        String sql = "INSERT INTO pedidos(subtotal, descuento, total) VALUES (?, ?, ?)";
        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setDouble(1, subtotal);
            ps.setDouble(2, descuento);
            ps.setDouble(3, total);
            ps.executeUpdate();
        }
    }
}
