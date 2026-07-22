package Vista;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmAcercaDe extends JDialog {

    public FrmAcercaDe(JFrame parent) {
        super(parent, "Acerca de", true);
        setSize(500, 520);
        setLocationRelativeTo(parent);
        setResizable(false);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBackground(Color.WHITE);

        // Header con fondo turquesa
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(new Color(0, 180, 200));
        header.setBorder(new EmptyBorder(25, 40, 20, 40));
        header.setMaximumSize(new Dimension(500, 160));

        JLabel lblLogo = new JLabel();
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/Vista/icons/Patitas_logo.png"));
            Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            lblLogo.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            lblLogo.setText("🐾");
            lblLogo.setFont(new Font("Dialog", Font.PLAIN, 50));
        }
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(lblLogo);

        header.add(Box.createVerticalStrut(10));

        JLabel lblNombre = new JLabel("Patas Al Dia");
        lblNombre.setFont(new Font("Segoe UI Black", Font.BOLD, 30));
        lblNombre.setForeground(Color.WHITE);
        lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
        header.add(lblNombre);

        panelPrincipal.add(header);

        // Contenido
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBackground(Color.WHITE);
        contenido.setBorder(new EmptyBorder(20, 40, 15, 40));

        JLabel lblSub = new JLabel("Sistema de Gestion Veterinaria");
        lblSub.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblSub.setForeground(new Color(60, 60, 60));
        lblSub.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(lblSub);

        contenido.add(Box.createVerticalStrut(5));

        JLabel lblVersion = new JLabel("Version 1.0");
        lblVersion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblVersion.setForeground(new Color(0, 150, 180));
        lblVersion.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(lblVersion);

        contenido.add(Box.createVerticalStrut(15));

        JSeparator sep1 = new JSeparator();
        sep1.setMaximumSize(new Dimension(400, 2));
        sep1.setForeground(new Color(220, 220, 220));
        sep1.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(sep1);

        contenido.add(Box.createVerticalStrut(15));

        // Descripcion
        JTextArea txtDesc = new JTextArea(
            "Sistema integral para la gestion de clinicas veterinarias.\n" +
            "Permite el registro de pacientes, asignacion automatica\n" +
            "de doctores por especialidad, control de caniles y\n" +
            "seguimiento de tratamientos en tiempo real."
        );
        txtDesc.setEditable(false);
        txtDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtDesc.setForeground(new Color(80, 80, 80));
        txtDesc.setBackground(Color.WHITE);
        txtDesc.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtDesc.setBorder(null);
        contenido.add(txtDesc);

        contenido.add(Box.createVerticalStrut(15));

        JSeparator sep2 = new JSeparator();
        sep2.setMaximumSize(new Dimension(400, 2));
        sep2.setForeground(new Color(220, 220, 220));
        sep2.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(sep2);

        contenido.add(Box.createVerticalStrut(12));

        // Desarrolladores
        JLabel lblDesarrolladores = new JLabel("Desarrolladores");
        lblDesarrolladores.setFont(new Font("Segoe UI Black", Font.BOLD, 14));
        lblDesarrolladores.setForeground(new Color(0, 150, 180));
        lblDesarrolladores.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(lblDesarrolladores);

        contenido.add(Box.createVerticalStrut(8));

        JLabel lblDev1 = new JLabel("Guerrero Huaman Nilton");
        lblDev1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDev1.setForeground(new Color(60, 60, 60));
        lblDev1.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(lblDev1);

        JLabel lblDev1Mail = new JLabel("guerrero.nilton@patitas.com");
        lblDev1Mail.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblDev1Mail.setForeground(new Color(130, 130, 130));
        lblDev1Mail.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(lblDev1Mail);

        contenido.add(Box.createVerticalStrut(8));

        JLabel lblDev2 = new JLabel("Machuca Huachos Alexander");
        lblDev2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDev2.setForeground(new Color(60, 60, 60));
        lblDev2.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(lblDev2);

        JLabel lblDev2Mail = new JLabel("machuca.alexander@patitas.com");
        lblDev2Mail.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblDev2Mail.setForeground(new Color(130, 130, 130));
        lblDev2Mail.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(lblDev2Mail);

        panelPrincipal.add(contenido);

        // Footer
        JPanel footer = new JPanel();
        footer.setBackground(new Color(245, 245, 245));
        footer.setBorder(new EmptyBorder(10, 0, 10, 0));
        footer.setMaximumSize(new Dimension(500, 35));

        JLabel lblCopy = new JLabel("2026 Patas Al Dia. Todos los derechos reservados.");
        lblCopy.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblCopy.setForeground(new Color(150, 150, 150));
        lblCopy.setAlignmentX(Component.CENTER_ALIGNMENT);
        footer.add(lblCopy);

        panelPrincipal.add(footer);

        add(panelPrincipal);
    }
}
