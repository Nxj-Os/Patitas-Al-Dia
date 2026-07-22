package Vista;

import Controlador.SistemaData;
import Modelo.Doctor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmListaDoctores extends javax.swing.JInternalFrame {

    private JTable tblDoctores;
    private JLabel lblTotal;

    public FrmListaDoctores() {
        super("Lista de Doctores", true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        initComponents();
        setSize(900, 480);
        actualizarTabla();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 15, 10, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // Titulo
        JLabel titulo = new JLabel("Doctores Registrados");
        titulo.setFont(new Font("Segoe UI Black", Font.BOLD, 28));
        titulo.setForeground(new Color(0, 180, 200));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Tabla
        tblDoctores = new JTable();
        tblDoctores.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblDoctores.setRowHeight(28);
        tblDoctores.setSelectionBackground(new Color(0, 204, 255));
        tblDoctores.setSelectionForeground(Color.WHITE);
        tblDoctores.getTableHeader().setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        tblDoctores.getTableHeader().setBackground(new Color(240, 240, 240));
        JScrollPane scroll = new JScrollPane(tblDoctores);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout(10, 0));
        panelInferior.setOpaque(false);

        lblTotal = new JLabel("Total: 0 doctores");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotal.setForeground(new Color(0, 100, 180));
        panelInferior.add(lblTotal, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelBotones.setOpaque(false);

        JButton btnNuevo = crearBoton("Nuevo Doctor", new Color(0, 200, 220), e -> MainFrame.agregarInternalFrame(new FrmRegistroDoctor()));
        JButton btnEditar = crearBoton("Editar", new Color(255, 180, 0), e -> editarDoctor());
        JButton btnEliminar = crearBoton("Eliminar", new Color(220, 60, 60), e -> eliminarDoctor());
        JButton btnVerCola = crearBoton("Ver Pacientes", new Color(0, 150, 200), e -> verColaDoctor());

        panelBotones.add(btnNuevo);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVerCola);

        panelInferior.add(panelBotones, BorderLayout.EAST);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private JButton crearBoton(String texto, Color color, java.awt.event.ActionListener action) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 36));
        btn.addActionListener(action);
        return btn;
    }

    private Doctor obtenerDoctorSeleccionado() {
        int fila = tblDoctores.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un doctor de la tabla.");
            return null;
        }
        String dni = tblDoctores.getValueAt(fila, 0).toString();
        return SistemaData.buscarDoctorPorDni(dni);
    }

    private void editarDoctor() {
        Doctor d = obtenerDoctorSeleccionado();
        if (d != null) {
            MainFrame.agregarInternalFrame(new FrmRegistroDoctor(d));
        }
    }

    private void eliminarDoctor() {
        Doctor d = obtenerDoctorSeleccionado();
        if (d == null) return;
        int confirmar = JOptionPane.showConfirmDialog(this,
            "Eliminar al doctor " + d.getNombre() + "?",
            "Confirmar eliminacion", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            if (SistemaData.eliminarDoctor(d.getDni())) {
                actualizarTabla();
                MainFrame.actualizarStatusBar();
                JOptionPane.showMessageDialog(this, "Doctor eliminado correctamente.");
            }
        }
    }

    private void verColaDoctor() {
        Doctor d = obtenerDoctorSeleccionado();
        if (d != null) {
            MainFrame.agregarInternalFrame(new FrmColaDoctor(d));
        }
    }

    public void actualizarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"DNI", "Nombre", "Especialidad", "Turno", "Colegiatura", "Cola"},
            0
        );
        for (Doctor d : SistemaData.listaDoctores) {
            modelo.addRow(new Object[]{
                d.getDni(), d.getNombre(), d.getEspecialidad(),
                d.getTurno(), d.getNroColegiatura(), d.getTamanoCola()
            });
        }
        tblDoctores.setModel(modelo);
        lblTotal.setText("Total: " + SistemaData.listaDoctores.size() + " doctores");
    }
}
