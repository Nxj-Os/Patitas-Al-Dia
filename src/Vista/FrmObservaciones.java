package Vista;

import Controlador.SistemaData;
import Modelo.ObservacionClinica;
import Modelo.Paciente;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FrmObservaciones extends javax.swing.JInternalFrame {

    private Paciente paciente;
    private JTable tblObservaciones;
    private JLabel lblTotal;
    private JTextField txtTemperatura, txtPeso, txtNotas;

    public FrmObservaciones(Paciente paciente) {
        super("Historial Clinico - " + paciente.getNombreMascota(), true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        this.paciente = paciente;
        initComponents();
        setSize(900, 550);
        actualizarTabla();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 15, 10, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // Titulo
        JPanel panelTitulo = new JPanel(new BorderLayout(0, 5));
        panelTitulo.setOpaque(false);

        JLabel titulo = new JLabel("Historial Clinico - " + paciente.getNombreMascota());
        titulo.setFont(new Font("Segoe UI Black", Font.BOLD, 26));
        titulo.setForeground(new Color(0, 180, 200));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(titulo, BorderLayout.NORTH);

        String infoPaciente = "Mascota: " + paciente.getNombreMascota() +
            " | Especie: " + paciente.getEspecie() +
            " | Doctor: " + (paciente.getDoctorAsignado().isEmpty() ? "Sin asignar" : paciente.getDoctorAsignado()) +
            " | Estado: " + paciente.getEstado();
        JLabel lblInfo = new JLabel(infoPaciente);
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblInfo.setForeground(new Color(100, 100, 100));
        lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
        panelTitulo.add(lblInfo, BorderLayout.SOUTH);

        panelPrincipal.add(panelTitulo, BorderLayout.NORTH);

        // Tabla de observaciones
        tblObservaciones = new JTable();
        tblObservaciones.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblObservaciones.setRowHeight(26);
        tblObservaciones.setSelectionBackground(new Color(0, 204, 255));
        tblObservaciones.setSelectionForeground(Color.WHITE);
        tblObservaciones.getTableHeader().setFont(new Font("Segoe UI Black", Font.BOLD, 12));
        tblObservaciones.getTableHeader().setBackground(new Color(240, 240, 240));
        JScrollPane scroll = new JScrollPane(tblObservaciones);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        // Formulario de nueva observacion
        JPanel panelFormulario = new JPanel(new BorderLayout(0, 8));
        panelFormulario.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 180, 200)),
            " Nueva Observacion Clinica ",
            javax.swing.border.TitledBorder.LEFT,
            javax.swing.border.TitledBorder.TOP,
            new Font("Segoe UI Black", Font.BOLD, 13),
            new Color(0, 150, 180)
        ));
        panelFormulario.setBackground(new Color(248, 252, 255));

        JPanel panelCampos = new JPanel(new GridBagLayout());
        panelCampos.setOpaque(false);
        panelCampos.setBorder(new EmptyBorder(8, 10, 5, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;

        Font lblFont = new Font("Segoe UI Black", Font.BOLD, 12);
        Font txtFont = new Font("Segoe UI", Font.PLAIN, 13);
        Dimension txtSize = new Dimension(120, 30);

        // Fila 1: Autor, Temperatura, Peso, Notas
        gbc.gridy = 0;

        gbc.gridx = 0;
        panelCampos.add(crearLabel("Autor:", lblFont), gbc);
        gbc.gridx = 1;
        JLabel lblAutorValor = new JLabel(paciente.getDoctorAsignado().isEmpty() ? "Sin doctor" : paciente.getDoctorAsignado());
        lblAutorValor.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblAutorValor.setForeground(new Color(0, 100, 180));
        lblAutorValor.setPreferredSize(new Dimension(180, 30));
        panelCampos.add(lblAutorValor, gbc);

        gbc.gridx = 2;
        panelCampos.add(crearLabel("Temp (C):", lblFont), gbc);
        gbc.gridx = 3;
        txtTemperatura = crearTextField(txtFont, txtSize);
        txtTemperatura.setToolTipText("Temperatura corporal en grados Celsius");
        panelCampos.add(txtTemperatura, gbc);

        gbc.gridx = 4;
        panelCampos.add(crearLabel("Peso (kg):", lblFont), gbc);
        gbc.gridx = 5;
        txtPeso = crearTextField(txtFont, txtSize);
        txtPeso.setToolTipText("Peso en kilogramos");
        panelCampos.add(txtPeso, gbc);

        // Fila 2: Notas
        gbc.gridy = 1;

        gbc.gridx = 0;
        panelCampos.add(crearLabel("Notas:", lblFont), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 5;
        txtNotas = crearTextField(txtFont, new Dimension(500, 30));
        txtNotas.setToolTipText("Observaciones clinicas libres");
        panelCampos.add(txtNotas, gbc);
        gbc.gridwidth = 1;

        panelFormulario.add(panelCampos, BorderLayout.CENTER);

        // Botones del formulario
        JPanel panelBotonesForm = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotonesForm.setOpaque(false);

        JButton btnRegistrar = crearBoton("Registrar Observacion", new Color(0, 200, 220), e -> registrarObservacion());
        JButton btnLimpiar = crearBoton("Limpiar", new Color(180, 180, 180), e -> limpiarFormulario());

        panelBotonesForm.add(btnRegistrar);
        panelBotonesForm.add(btnLimpiar);

        panelFormulario.add(panelBotonesForm, BorderLayout.SOUTH);

        // Panel inferior con total y botones
        JPanel panelInferior = new JPanel(new BorderLayout(10, 0));
        panelInferior.setOpaque(false);

        lblTotal = new JLabel("Total: 0 observaciones");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblTotal.setForeground(new Color(0, 100, 180));
        panelInferior.add(lblTotal, BorderLayout.WEST);

        JPanel panelBotonesInf = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelBotonesInf.setOpaque(false);

        JButton btnRefrescar = crearBoton("Refrescar", new Color(0, 150, 200), e -> actualizarTabla());
        JButton btnCerrar = crearBoton("Cerrar", new Color(220, 80, 80), e -> dispose());

        panelBotonesInf.add(btnRefrescar);
        panelBotonesInf.add(btnCerrar);

        panelInferior.add(panelBotonesInf, BorderLayout.EAST);

        // Empaquetar formulario + panel inferior en el sur
        JPanel wrapperSur = new JPanel(new BorderLayout());
        wrapperSur.setOpaque(false);
        wrapperSur.add(panelFormulario, BorderLayout.CENTER);
        wrapperSur.add(panelInferior, BorderLayout.SOUTH);
        panelPrincipal.add(wrapperSur, BorderLayout.SOUTH);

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
        btn.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(180, 36));
        btn.addActionListener(action);
        return btn;
    }

    private void registrarObservacion() {
        if (txtTemperatura.getText().trim().isEmpty() ||
            txtPeso.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Complete Temperatura y Peso.",
                "Campos requeridos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double temperatura;
        double peso;

        try {
            temperatura = Double.parseDouble(txtTemperatura.getText().trim());
            peso = Double.parseDouble(txtPeso.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Verifique que Temperatura y Peso sean valores numericos validos.",
                "Error de formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String notas = txtNotas.getText().trim();
        String autor = paciente.getDoctorAsignado().isEmpty() ? "Sin asignar" : paciente.getDoctorAsignado();
        long fechaHora = System.currentTimeMillis();

        ObservacionClinica obs = new ObservacionClinica(
            fechaHora, autor, temperatura, peso, notas
        );

        paciente.addObservacion(obs);
        SistemaData.guardarEnFichero();
        actualizarTabla();
        limpiarFormulario();

        JOptionPane.showMessageDialog(this,
            "Observacion registrada correctamente.\n" +
            "Fecha: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date(fechaHora)),
            "Observacion Registrada", JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiarFormulario() {
        txtTemperatura.setText("");
        txtPeso.setText("");
        txtNotas.setText("");
    }

    public void actualizarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Fecha/Hora", "Autor", "Temp (C)", "Peso (kg)", "Notas"},
            0
        );
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        for (ObservacionClinica obs : paciente.getObservaciones()) {
            modelo.addRow(new Object[]{
                sdf.format(new Date(obs.getFechaHora())),
                obs.getAutor(),
                obs.getTemperatura(),
                obs.getPeso(),
                obs.getNotas()
            });
        }
        tblObservaciones.setModel(modelo);
        lblTotal.setText("Total: " + paciente.getObservaciones().size() + " observaciones");
    }
}
