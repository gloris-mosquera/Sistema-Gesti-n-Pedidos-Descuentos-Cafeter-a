package vista;

import logica.CalculadoraDescuento;
import persistencia.ConexionBD;
import persistencia.PedidoDAO;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

public class VentanaPrincipal extends JFrame {
    private final JTextField campoMonto = new JTextField(12);
    private final JTextArea areaResultado = new JTextArea(10, 34);
    private final CalculadoraDescuento calculadora = new CalculadoraDescuento();
    private final PedidoDAO pedidoDAO = new PedidoDAO();
    private final NumberFormat moneda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO"));

    public VentanaPrincipal() {
        setTitle("Sistema de descuentos - Cafetería");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(560, 420);
        setLocationRelativeTo(null);
        construirInterfaz();
        verificarBaseDatos();
    }

    private void construirInterfaz() {
        JPanel principal = new JPanel(new BorderLayout(12, 12));
        principal.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        principal.setBackground(new Color(248, 247, 243));

        JLabel titulo = new JLabel("CAFETERÍA | Gestión de pedidos", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        titulo.setForeground(new Color(80, 55, 38));
        principal.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.LINE_END;
        centro.add(new JLabel("Subtotal del pedido ($):"), c);
        c.gridx = 1; c.anchor = GridBagConstraints.LINE_START;
        campoMonto.setText("15000");
        centro.add(campoMonto, c);

        JButton boton = new JButton("Calcular descuento y guardar");
        boton.setBackground(new Color(112, 75, 48));
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        c.gridx = 0; c.gridy = 1; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        centro.add(boton, c);

        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(areaResultado);
        c.gridx = 0; c.gridy = 2; c.gridwidth = 2; c.fill = GridBagConstraints.BOTH;
        c.weightx = 1; c.weighty = 1;
        centro.add(scroll, c);

        boton.addActionListener(e -> calcularPedido());
        principal.add(centro, BorderLayout.CENTER);
        setContentPane(principal);
    }

    private void verificarBaseDatos() {
        try {
            ConexionBD.inicializar();
            areaResultado.setText("Conexión a SQLite establecida correctamente.\n"
                    + "Tabla 'pedidos' verificada.\n\n"
                    + "Ingrese el subtotal y presione el botón para calcular.");
        } catch (SQLException ex) {
            areaResultado.setText("No fue posible conectar con SQLite.\n"
                    + "Detalle: " + ex.getMessage() + "\n"
                    + "Verifique que el controlador sqlite-jdbc esté agregado al proyecto.");
        }
    }

    private void calcularPedido() {
        try {
            String texto = campoMonto.getText().trim().replace(",", ".");
            double subtotal = Double.parseDouble(texto);
            if (!Double.isFinite(subtotal) || subtotal < 0) {
                throw new IllegalArgumentException("Ingrese un monto válido mayor o igual a cero.");
            }

            double descuento = calculadora.calcularDescuento(subtotal);
            double total = calculadora.calcularTotal(subtotal);

            String resultado = "RESUMEN DEL PEDIDO\n"
                    + "----------------------------------\n"
                    + "Subtotal:  " + moneda.format(subtotal) + "\n"
                    + "Descuento: " + moneda.format(descuento) + "\n"
                    + "Total:     " + moneda.format(total) + "\n"
                    + "----------------------------------\n"
                    + (subtotal > 10.0 ? "Se aplicó el 15% de descuento." : "No aplica descuento (subtotal <= $10).");

            try {
                pedidoDAO.guardar(subtotal, descuento, total);
                resultado += "\nPedido guardado correctamente en SQLite.";
            } catch (SQLException ex) {
                resultado += "\nNo se pudo guardar en SQLite: " + ex.getMessage();
            }
            areaResultado.setText(resultado);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un valor numérico válido.",
                    "Dato incorrecto", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dato incorrecto", JOptionPane.WARNING_MESSAGE);
        }
    }
}
