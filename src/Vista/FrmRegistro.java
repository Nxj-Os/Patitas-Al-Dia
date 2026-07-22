package Vista;

import Controlador.SistemaData;
import Modelo.Dueno;
import Modelo.Doctor;
import Modelo.Paciente;
import Modelo.Tratamiento;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmRegistro extends javax.swing.JInternalFrame {

    private JTextField txtNombreMascota, txtEdad, txtDni, txtNombreDueno, txtTelefono;
    private JComboBox<String> cmbEspecie, cmbTratamiento;

    public FrmRegistro() {
        super("Registro de Pacientes", true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        initComponents();
        setSize(750, 520);
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(new EmptyBorder(15, 20, 15, 20));
        panelPrincipal.setBackground(Color.WHITE);

        // Titulo
        JLabel titulo = new JLabel("Nuevo Paciente");
        titulo.setFont(new Font("Segoe UI Black", Font.BOLD, 28));
        titulo.setForeground(new Color(0, 180, 200));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Formulario central
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setOpaque(false);
        panelForm.setBorder(new EmptyBorder(10, 40, 10, 40));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;

        Font lblFont = new Font("Segoe UI Black", Font.BOLD, 14);
        Font txtFont = new Font("Segoe UI", Font.PLAIN, 14);
        Dimension txtSize = new Dimension(250, 32);

        // Datos Mascota
        JLabel lblMascota = new JLabel("Datos Mascota");
        lblMascota.setFont(new Font("Segoe UI Black", Font.BOLD, 18));
        lblMascota.setForeground(new Color(0, 150, 180));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panelForm.add(lblMascota, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 0;
        panelForm.add(crearLabel("Nombre Mascota:", lblFont), gbc);
        txtNombreMascota = crearTextField(txtFont, txtSize);
        gbc.gridx = 1;
        panelForm.add(txtNombreMascota, gbc);

        gbc.gridy = 2; gbc.gridx = 0;
        panelForm.add(crearLabel("Especie:", lblFont), gbc);
        cmbEspecie = new JComboBox<>(new String[]{"Perro", "Gato", "Conejo", "Hamster", "Ave/loro", "Reptil", "Tortuga", "Huron", "Otro"});
        cmbEspecie.setFont(txtFont);
        cmbEspecie.setPreferredSize(txtSize);
        gbc.gridx = 1;
        panelForm.add(cmbEspecie, gbc);

        gbc.gridy = 3; gbc.gridx = 0;
        panelForm.add(crearLabel("Edad:", lblFont), gbc);
        txtEdad = crearTextField(txtFont, txtSize);
        gbc.gridx = 1;
        panelForm.add(txtEdad, gbc);

        gbc.gridy = 4; gbc.gridx = 0;
        panelForm.add(crearLabel("Tratamiento:", lblFont), gbc);
        cmbTratamiento = new JComboBox<>(new String[]{
            "Urgencia / Cirugia (3 horas)",
            "Hospitalizacion / Infecciosos (24 horas)",
            "Monitoreo Post-Operatorio (6 horas)",
            "Traumatologia / Reposo (12 horas)",
            "Vacunacion y Observacion (30 Minutos)",
            "Tratamiento Antiparasitario (1 Hora)"
        });
        cmbTratamiento.setFont(txtFont);
        cmbTratamiento.setPreferredSize(txtSize);
        gbc.gridx = 1;
        panelForm.add(cmbTratamiento, gbc);

        // Separador vertical
        JSeparator sep = new JSeparator(SwingConstants.VERTICAL);
        sep.setPreferredSize(new Dimension(2, 200));
        gbc.gridy = 1; gbc.gridx = 2; gbc.gridheight = 5;
        panelForm.add(sep, gbc);
        gbc.gridheight = 1;

        // Datos Dueño
        JLabel lblDueno = new JLabel("Datos Dueño");
        lblDueno.setFont(new Font("Segoe UI Black", Font.BOLD, 18));
        lblDueno.setForeground(new Color(0, 150, 180));
        gbc.gridx = 3; gbc.gridy = 0; gbc.gridwidth = 2;
        panelForm.add(lblDueno, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1; gbc.gridx = 3;
        panelForm.add(crearLabel("DNI:", lblFont), gbc);
        txtDni = crearTextField(txtFont, txtSize);
        gbc.gridx = 4;
        panelForm.add(txtDni, gbc);

        gbc.gridy = 2; gbc.gridx = 3;
        panelForm.add(crearLabel("Nombre:", lblFont), gbc);
        txtNombreDueno = crearTextField(txtFont, txtSize);
        gbc.gridx = 4;
        panelForm.add(txtNombreDueno, gbc);

        gbc.gridy = 3; gbc.gridx = 3;
        panelForm.add(crearLabel("Telefono:", lblFont), gbc);
        txtTelefono = crearTextField(txtFont, txtSize);
        gbc.gridx = 4;
        panelForm.add(txtTelefono, gbc);

        panelPrincipal.add(panelForm, BorderLayout.CENTER);

        // Panel botones inferiores
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setOpaque(false);

        JButton btnRegistrar = crearBoton("Registrar", new Color(0, 200, 220), e -> registrar());
        JButton btnLimpiar = crearBoton("Limpiar", new Color(180, 180, 180), e -> limpiarFormulario());
        JButton btnVerLista = crearBoton("Ver Lista Pacientes", new Color(0, 150, 200), e -> MainFrame.agregarInternalFrame(new FrmListaPacientes()));

        panelBotones.add(btnRegistrar);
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

    private JTextField crearTextField(Font font, Dimension size) {
        JTextField txt = new JTextField();
        txt.setFont(font);
        txt.setPreferredSize(size);
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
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
        btn.setPreferredSize(new Dimension(200, 45));
        btn.addActionListener(action);
        return btn;
    }

    private void registrar() {
        if (txtNombreMascota.getText().isEmpty() || txtDni.getText().isEmpty() ||
            txtNombreDueno.getText().isEmpty() || txtEdad.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios");
            return;
        }

        String nombreM = txtNombreMascota.getText();
        String especie = cmbEspecie.getSelectedItem().toString();
        int edad = Integer.parseInt(txtEdad.getText());
        String dni = txtDni.getText();
        String nombreD = txtNombreDueno.getText();
        String telefono = txtTelefono.getText();

        String item = cmbTratamiento.getSelectedItem().toString();
        String nombreT, tiempoT;
        if (item.contains("Urgencia")) { nombreT = "Urgencia / Cirugia"; tiempoT = "3 horas"; }
        else if (item.contains("Hospitalizacion")) { nombreT = "Hospitalizacion / Infecciosos"; tiempoT = "24 horas"; }
        else if (item.contains("Monitoreo")) { nombreT = "Monitoreo Post-Operatorio"; tiempoT = "6 horas"; }
        else if (item.contains("Traumatologia")) { nombreT = "Traumatologia / Reposo"; tiempoT = "12 horas"; }
        else if (item.contains("Vacunacion")) { nombreT = "Vacunacion y Observacion"; tiempoT = "30 minutos"; }
        else { nombreT = "Tratamiento Antiparasitario"; tiempoT = "1 hora"; }

        Dueno d = new Dueno(dni, nombreD, telefono, "", "");
        Tratamiento t = new Tratamiento(nombreT, tiempoT);
        Paciente p = new Paciente(nombreM, especie, edad, d, t);

        for (int i = 0; i < SistemaData.pabellonCaniles.length; i++) {
            if (SistemaData.pabellonCaniles[i].isDisponible()) {
                p.setNumeroCanilAsignado(i + 1);
                SistemaData.pabellonCaniles[i].asignarPaciente(p);
                break;
            }
        }

        Doctor doc = SistemaData.asignarDoctor(p);
        SistemaData.listaPacientes.add(p);
        SistemaData.guardarEnFichero();
        MainFrame.actualizarStatusBar();
        limpiarFormulario();
        String esp = p.getEspecialidadRequerida();
        JOptionPane.showMessageDialog(this,
            "Paciente internado correctamente.\n" +
            "Especialidad requerida: " + esp + "\n" +
            "Doctor asignado: " + (doc != null ? doc.getNombre() + " (" + doc.getEspecialidad() + ")" : "Ninguno"));
    }

    private void limpiarFormulario() {
        txtNombreMascota.setText("");
        txtDni.setText("");
        txtNombreDueno.setText("");
        txtEdad.setText("");
        txtTelefono.setText("");
        cmbEspecie.setSelectedIndex(0);
        cmbTratamiento.setSelectedIndex(0);
    }
}
