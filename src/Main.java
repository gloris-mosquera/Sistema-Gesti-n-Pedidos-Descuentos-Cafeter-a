import vista.VentanaPrincipal;

import javax.swing.SwingUtilities;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        new File("database").mkdirs();
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
