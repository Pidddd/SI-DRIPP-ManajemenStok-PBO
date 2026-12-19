package id.ac.polinema.sidripp;

import id.ac.polinema.sidripp.ui.FormLogin;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new FormLogin().setVisible(true);
        });
    }
}
