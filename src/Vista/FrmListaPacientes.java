package Vista;

import Controlador.SistemaData;
import Modelo.Paciente;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmListaPacientes extends javax.swing.JInternalFrame {

    private JTable tblPacientes;
    private JLabel lblTotal;

    public FrmListaPacientes() {
        super("Lista de Pacientes", true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setSize(900, 500);
        SistemaData.cargarDesdeFichero();
        initComponents();
        actualizarTabla();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 15, 10, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // Titulo
        JLabel titulo = new JLabel("Pacientes Registrados");
        titulo.setFont(new Font("Segoe UI Black", Font.BOLD, 28));
        titulo.setForeground(new Color(0, 180, 200));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Tabla
        tblPacientes = new JTable();
        tblPacientes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblPacientes.setRowHeight(28);
        tblPacientes.setSelectionBackground(new Color(0, 204, 255));
        tblPacientes.setSelectionForeground(Color.WHITE);
        tblPacientes.getTableHeader().setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        tblPacientes.getTableHeader().setBackground(new Color(240, 240, 240));
        JScrollPane scroll = new JScrollPane(tblPacientes);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout(10, 0));
        panelInferior.setOpaque(false);

        lblTotal = new JLabel("Total: 0 pacientes");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotal.setForeground(new Color(0, 100, 180));
        panelInferior.add(lblTotal, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelBotones.setOpaque(false);

        JButton btnDarAlta = crearBoton("Dar de Alta", new Color(0, 200, 80), e -> darAlta());
        JButton btnEliminar = crearBoton("Eliminar", new Color(220, 50, 50), e -> eliminar());
        JButton btnHistorial = crearBoton("Historial Clinico", new Color(0, 150, 180), e -> historialClinico());
        JButton btnCaniles = crearBoton("Ver Caniles", new Color(200, 180, 0), e -> MainFrame.agregarInternalFrame(new FrmControlCaniles()));
        JButton btnDoctores = crearBoton("Ver Doctores", new Color(80, 160, 220), e -> MainFrame.agregarInternalFrame(new FrmDoctores()));

        panelBotones.add(btnDarAlta);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnCaniles);
        panelBotones.add(btnDoctores);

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
        btn.setPreferredSize(new Dimension(140, 38));
        btn.addActionListener(action);
        return btn;
    }

    private void darAlta() {
        int fila = tblPacientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente de la tabla.");
            return;
        }
        if (fila >= SistemaData.listaPacientes.size()) {
            JOptionPane.showMessageDialog(this, "Error: indice fuera de rango.");
            return;
        }
        Paciente p = SistemaData.listaPacientes.get(fila);
        if (p.isDadoDeAlta()) {
            JOptionPane.showMessageDialog(this, "Este paciente ya fue dado de alta.");
            return;
        }
        p.setDadoDeAlta(true);
        if (p.getNumeroCanilAsignado() >= 1 && p.getNumeroCanilAsignado() <= 10) {
            SistemaData.pabellonCaniles[p.getNumeroCanilAsignado() - 1].liberarCanil();
        }
        SistemaData.guardarEnFichero();
        actualizarTabla();
        MainFrame.actualizarStatusBar();
        JOptionPane.showMessageDialog(this, "Paciente dado de alta correctamente.");
    }

    private void historialClinico() {
        int fila = tblPacientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente de la tabla.");
            return;
        }
        if (fila >= SistemaData.listaPacientes.size()) {
            JOptionPane.showMessageDialog(this, "Error: indice fuera de rango.");
            return;
        }
        Paciente p = SistemaData.listaPacientes.get(fila);
        MainFrame.agregarInternalFrame(new FrmObservaciones(p));
    }

    private void eliminar() {
        int fila = tblPacientes.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente.");
            return;
        }
        if (fila >= SistemaData.listaPacientes.size()) {
            JOptionPane.showMessageDialog(this, "Error: indice fuera de rango.");
            return;
        }
        Paciente p = SistemaData.listaPacientes.get(fila);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "Confirmar eliminacion de: " + p.getNombreMascota() + " (" + p.getDueno().getNombre() + ")?");
        if (confirmar == JOptionPane.YES_OPTION) {
            if (p.getNumeroCanilAsignado() >= 1 && p.getNumeroCanilAsignado() <= 10) {
                SistemaData.pabellonCaniles[p.getNumeroCanilAsignado() - 1].liberarCanil();
            }
            SistemaData.listaPacientes.remove(fila);
            SistemaData.guardarEnFichero();
            actualizarTabla();
            MainFrame.actualizarStatusBar();
            JOptionPane.showMessageDialog(this, "Registro eliminado.");
        }
    }

    public void actualizarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Mascota", "Especie", "Edad", "Doctor", "DNI Dueño", "Canil", "Estado"},
            0
        );
        for (Paciente p : SistemaData.listaPacientes) {
            modelo.addRow(new Object[]{
                p.getNombreMascota(),
                p.getEspecie(),
                p.getEdad(),
                p.getDoctorAsignado(),
                p.getDueno().getDni(),
                p.getNumeroCanilAsignado() > 0 ? p.getNumeroCanilAsignado() : "-",
                p.getEstado()
            });
        }
        tblPacientes.setModel(modelo);
        lblTotal.setText("Total: " + SistemaData.listaPacientes.size() + " pacientes");
    }
}
