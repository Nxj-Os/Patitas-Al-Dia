package Main;

import Vista.FrmLogin;
import Vista.MainFrame;
import javax.swing.UIManager;

public class Principal {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
        }

        java.awt.EventQueue.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);

            FrmLogin login = new FrmLogin();
            MainFrame.agregarInternalFrame(login);
        });
    }
}
