package Vista;

import Reportes.*;
import Controlador.SistemaData;
import Modelo.Paciente;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmReportes extends JInternalFrame {

    private JComboBox<String> cmbEspecie, cmbEstado;

    public FrmReportes() {
        super("Generador de Reportes", true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        SistemaData.cargarDesdeFichero();
        initComponents();
        setSize(700, 520);
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(new EmptyBorder(15, 20, 15, 20));
        panelPrincipal.setBackground(Color.WHITE);

        JLabel titulo = new JLabel("Generador de Reportes PDF");
        titulo.setFont(new Font("Segoe UI Black", Font.BOLD, 28));
        titulo.setForeground(new Color(0, 180, 200));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setOpaque(false);
        panelCentral.setBorder(new EmptyBorder(10, 30, 10, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font lblFont = new Font("Segoe UI Black", Font.BOLD, 13);
        Font btnFont = new Font("Segoe UI Black", Font.BOLD, 12);

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblSeccion = new JLabel("Seleccionar tipo de reporte:");
        lblSeccion.setFont(new Font("Segoe UI Black", Font.BOLD, 16));
        lblSeccion.setForeground(new Color(0, 150, 180));
        panelCentral.add(lblSeccion, gbc);

        gbc.gridy = 1; gbc.gridwidth = 1;
        JButton btnPacientes = crearBotonReporte("Reporte de Pacientes", new Color(0, 200, 220),
            "Lista completa de pacientes con filtros opcionales", e -> reportePacientes());
        gbc.gridx = 0; gbc.gridwidth = 2;
        panelCentral.add(btnPacientes, gbc);

        gbc.gridy = 2;
        JButton btnDoctores = crearBotonReporte("Reporte de Doctores", new Color(0, 180, 200),
            "Doctores, especialidades y carga de trabajo", e -> reporteDoctores());
        panelCentral.add(btnDoctores, gbc);

        gbc.gridy = 3;
        JButton btnCaniles = crearBotonReporte("Reporte de Caniles", new Color(200, 180, 0),
            "Estado del pabellón de caniles", e -> new ReporteCaniles().generar());
        panelCentral.add(btnCaniles, gbc);

        gbc.gridy = 4;
        JButton btnTratamientos = crearBotonReporte("Reporte de Tratamientos", new Color(0, 150, 200),
            "Estado de tratamientos activos y finalizados", e -> new ReporteTratamientos().generar());
        panelCentral.add(btnTratamientos, gbc);

        gbc.gridy = 5;
        JButton btnAltas = crearBotonReporte("Reporte de Altas", new Color(0, 200, 80),
            "Pacientes dados de alta", e -> new ReporteAltas().generar());
        panelCentral.add(btnAltas, gbc);

        gbc.gridy = 6;
        JButton btnEstadistico = crearBotonReporte("Reporte Estadístico", new Color(100, 180, 100),
            "Dashboard con estadísticas generales", e -> new ReporteEstadistico().generar());
        panelCentral.add(btnEstadistico, gbc);

        gbc.gridy = 7;
        JButton btnObservaciones = crearBotonReporte("Reporte de Observaciones Clinicas", new Color(0, 120, 180),
            "Historial clinico de observaciones por paciente", e -> reporteObservaciones());
        panelCentral.add(btnObservaciones, gbc);

        panelPrincipal.add(panelCentral, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelInferior.setOpaque(false);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(btnFont);
        btnCerrar.setBackground(new Color(220, 80, 80));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBorderPainted(false);
        btnCerrar.setPreferredSize(new Dimension(150, 40));
        btnCerrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCerrar.addActionListener(e -> dispose());
        panelInferior.add(btnCerrar);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private JButton crearBotonReporte(String texto, Color color, String tooltip, java.awt.event.ActionListener action) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(450, 45));
        btn.setToolTipText(tooltip);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setIconTextGap(10);
        btn.addActionListener(action);
        return btn;
    }

    private void reportePacientes() {
        String[] opciones = {"Todos", "Perro", "Gato", "Conejo", "Hamster", "Ave/loro", "Reptil", "Tortuga", "Huron", "Otro"};
        String[] estados = {"Todos", "EN PROCESO", "TERMINADO", "DADO DE ALTA"};

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        Font lblFont = new Font("Segoe UI", Font.BOLD, 13);

        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblEsp = new JLabel("Especie:");
        lblEsp.setFont(lblFont);
        panel.add(lblEsp, gbc);
        gbc.gridx = 1;
        cmbEspecie = new JComboBox<>(opciones);
        cmbEspecie.setPreferredSize(new Dimension(180, 30));
        panel.add(cmbEspecie, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblEst = new JLabel("Estado:");
        lblEst.setFont(lblFont);
        panel.add(lblEst, gbc);
        gbc.gridx = 1;
        cmbEstado = new JComboBox<>(estados);
        cmbEstado.setPreferredSize(new Dimension(180, 30));
        panel.add(cmbEstado, gbc);

        int resultado = JOptionPane.showConfirmDialog(this, panel,
            "Filtros del Reporte de Pacientes", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (resultado == JOptionPane.OK_OPTION) {
            String especie = cmbEspecie.getSelectedItem().toString();
            String estado = cmbEstado.getSelectedItem().toString();
            new ReportePacientes(especie, estado).generar();
        }
    }

    private void reporteDoctores() {
        new ReporteDoctores().generar();
    }

    private void reporteObservaciones() {
        if (SistemaData.listaPacientes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay pacientes registrados.", "Sin datos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] nombres = new String[SistemaData.listaPacientes.size()];
        for (int i = 0; i < SistemaData.listaPacientes.size(); i++) {
            Paciente p = SistemaData.listaPacientes.get(i);
            nombres[i] = p.getNombreMascota() + " (" + p.getDueno().getNombre() + ")";
        }

        String seleccion = (String) JOptionPane.showInputDialog(
            this,
            "Seleccione un paciente:",
            "Reporte de Observaciones",
            JOptionPane.QUESTION_MESSAGE,
            null,
            nombres,
            nombres[0]
        );

        if (seleccion != null) {
            for (int i = 0; i < nombres.length; i++) {
                if (nombres[i].equals(seleccion)) {
                    new ReporteObservaciones(SistemaData.listaPacientes.get(i)).generar();
                    break;
                }
            }
        }
    }
}
