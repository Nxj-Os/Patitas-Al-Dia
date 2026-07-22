package Vista;

import Controlador.SistemaData;
import Modelo.Doctor;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmRegistroDoctor extends javax.swing.JInternalFrame {

    private JTextField txtDni, txtNombre, txtTelefono, txtCorreo, txtColegiatura;
    private JComboBox<String> cmbEspecialidad, cmbTurno;
    private String dniOriginal = null;

    public FrmRegistroDoctor() {
        super("Registrar Doctor", true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        initComponents();
        setSize(600, 480);
    }

    public FrmRegistroDoctor(Doctor doctor) {
        super("Editar Doctor", true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        dniOriginal = doctor.getDni();
        initComponents();
        setSize(600, 480);
        cargarDoctor(doctor);
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(new EmptyBorder(15, 25, 15, 25));
        panelPrincipal.setBackground(Color.WHITE);

        // Titulo
        JLabel titulo = new JLabel(dniOriginal != null ? "Editar Doctor" : "Registrar Nuevo Doctor");
        titulo.setFont(new Font("Segoe UI Black", Font.BOLD, 26));
        titulo.setForeground(new Color(0, 180, 200));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Formulario
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setOpaque(false);
        panelForm.setBorder(new EmptyBorder(10, 30, 10, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font lblFont = new Font("Segoe UI Black", Font.BOLD, 14);
        Font txtFont = new Font("Segoe UI", Font.PLAIN, 14);
        Dimension txtSize = new Dimension(280, 34);

        // DNI
        gbc.gridx = 0; gbc.gridy = 0;
        panelForm.add(crearLabel("DNI:", lblFont), gbc);
        gbc.gridx = 1;
        txtDni = crearCampo(txtFont, txtSize);
        panelForm.add(txtDni, gbc);

        // Nombre
        gbc.gridx = 0; gbc.gridy = 1;
        panelForm.add(crearLabel("Nombre Completo:", lblFont), gbc);
        gbc.gridx = 1;
        txtNombre = crearCampo(txtFont, txtSize);
        panelForm.add(txtNombre, gbc);

        // Telefono
        gbc.gridx = 0; gbc.gridy = 2;
        panelForm.add(crearLabel("Telefono:", lblFont), gbc);
        gbc.gridx = 1;
        txtTelefono = crearCampo(txtFont, txtSize);
        panelForm.add(txtTelefono, gbc);

        // Correo
        gbc.gridx = 0; gbc.gridy = 3;
        panelForm.add(crearLabel("Correo:", lblFont), gbc);
        gbc.gridx = 1;
        txtCorreo = crearCampo(txtFont, txtSize);
        panelForm.add(txtCorreo, gbc);

        // Colegiatura
        gbc.gridx = 0; gbc.gridy = 4;
        panelForm.add(crearLabel("Colegiatura:", lblFont), gbc);
        gbc.gridx = 1;
        txtColegiatura = crearCampo(txtFont, txtSize);
        panelForm.add(txtColegiatura, gbc);

        // Especialidad
        gbc.gridx = 0; gbc.gridy = 5;
        panelForm.add(crearLabel("Especialidad:", lblFont), gbc);
        gbc.gridx = 1;
        cmbEspecialidad = new JComboBox<>(SistemaData.ESPECIALIDADES);
        cmbEspecialidad.setFont(txtFont);
        cmbEspecialidad.setPreferredSize(txtSize);
        panelForm.add(cmbEspecialidad, gbc);

        // Turno
        gbc.gridx = 0; gbc.gridy = 6;
        panelForm.add(crearLabel("Turno:", lblFont), gbc);
        gbc.gridx = 1;
        cmbTurno = new JComboBox<>(SistemaData.TURNOS);
        cmbTurno.setFont(txtFont);
        cmbTurno.setPreferredSize(txtSize);
        panelForm.add(cmbTurno, gbc);

        panelPrincipal.add(panelForm, BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setOpaque(false);

        JButton btnAccion = crearBoton(dniOriginal != null ? "Actualizar" : "Registrar", new Color(0, 200, 220), e -> accion());
        JButton btnLimpiar = crearBoton("Limpiar", new Color(180, 180, 180), e -> limpiar());
        JButton btnVerLista = crearBoton("Ver Lista Doctores", new Color(0, 150, 200), e -> MainFrame.agregarInternalFrame(new FrmListaDoctores()));

        panelBotones.add(btnAccion);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnVerLista);

        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private JLabel crearLabel(String texto, Font font) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(font);
        return lbl;
    }

    private JTextField crearCampo(Font font, Dimension size) {
        JTextField txt = new JTextField();
        txt.setFont(font);
        txt.setPreferredSize(size);
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return txt;
    }

    private JButton crearBoton(String texto, Color color, java.awt.event.ActionListener action) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI Black", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(180, 42));
        btn.addActionListener(action);
        return btn;
    }

    private void cargarDoctor(Doctor d) {
        txtDni.setText(d.getDni());
        txtNombre.setText(d.getNombre());
        txtTelefono.setText(d.getTelefono());
        txtCorreo.setText(d.getCorreo());
        txtColegiatura.setText(d.getNroColegiatura());
        cmbEspecialidad.setSelectedItem(d.getEspecialidad());
        cmbTurno.setSelectedItem(d.getTurno());
        txtDni.setEditable(false);
    }

    private void accion() {
        if (!validarCampos()) return;
        Doctor d = new Doctor(
            txtDni.getText().trim(),
            txtNombre.getText().trim(),
            txtTelefono.getText().trim(),
            txtCorreo.getText().trim(),
            txtColegiatura.getText().trim(),
            cmbEspecialidad.getSelectedItem().toString(),
            cmbTurno.getSelectedItem().toString()
        );
        if (dniOriginal != null) {
            if (SistemaData.actualizarDoctor(dniOriginal, d)) {
                MainFrame.actualizarStatusBar();
                JOptionPane.showMessageDialog(this, "Doctor actualizado correctamente.");
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            if (SistemaData.registrarDoctor(d)) {
                MainFrame.actualizarStatusBar();
                JOptionPane.showMessageDialog(this, "Doctor registrado correctamente.");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "Ya existe un doctor con ese DNI.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpiar() {
        txtDni.setText("");
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtColegiatura.setText("");
        cmbEspecialidad.setSelectedIndex(0);
        cmbTurno.setSelectedIndex(0);
        txtDni.setEditable(true);
        dniOriginal = null;
    }

    private boolean validarCampos() {
        if (txtDni.getText().trim().isEmpty() || txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "DNI y Nombre son obligatorios.");
            return false;
        }
        return true;
    }
}
