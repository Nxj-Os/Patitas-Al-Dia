package Vista;

import Controlador.SistemaData;
import Modelo.Doctor;
import Modelo.Paciente;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainFrame extends JFrame {
    private static JDesktopPane desktopPane;
    private static JMenuBar menuBar;
    private static JToolBar toolBar;
    private static JPanel statusBar;
    private static JLabel lblEstado;
    private static JLabel lblPacientes;
    private static JLabel lblDoctores;
    private static JLabel lblFecha;
    private static Timer timerFecha;

    public MainFrame() {
        setTitle("Patas Al Dia - Sistema Veterinaria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setMinimumSize(new Dimension(1000, 600));
        setLocationRelativeTo(null);

        desktopPane = new JDesktopPane();
        desktopPane.setBackground(new Color(204, 204, 204));

        crearMenuBar();
        crearToolBar();
        crearStatusBar();

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(toolBar, BorderLayout.NORTH);
        panelPrincipal.add(desktopPane, BorderLayout.CENTER);
        panelPrincipal.add(statusBar, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
        setJMenuBar(menuBar);

        menuBar.setVisible(false);
        toolBar.setVisible(false);
        statusBar.setVisible(false);

        timerFecha = new Timer(60000, e -> actualizarFecha());
        timerFecha.start();
    }

    private void crearMenuBar() {
        menuBar = new JMenuBar();
        menuBar.setBackground(new Color(240, 240, 240));
        menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(180, 180, 180)));

        // Menu Archivo
        JMenu menuArchivo = new JMenu("Archivo");
        menuArchivo.setMnemonic('A');
        JMenuItem itemNuevo = new JMenuItem("Nuevo Paciente");
        itemNuevo.setAccelerator(KeyStroke.getKeyStroke("control N"));
        itemNuevo.addActionListener(e -> abrirRegistro());
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.setAccelerator(KeyStroke.getKeyStroke("alt F4"));
        itemSalir.addActionListener(e -> System.exit(0));
        menuArchivo.add(itemNuevo);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        // Menu Consultas
        JMenu menuConsultas = new JMenu("Consultas");
        menuConsultas.setMnemonic('C');
        JMenuItem itemDoctores = new JMenuItem("Doctores");
        itemDoctores.setAccelerator(KeyStroke.getKeyStroke("control D"));
        itemDoctores.addActionListener(e -> abrirDoctores());
        JMenuItem itemCaniles = new JMenuItem("Control Caniles");
        itemCaniles.setAccelerator(KeyStroke.getKeyStroke("control K"));
        itemCaniles.addActionListener(e -> abrirCaniles());
        JMenuItem itemCola = new JMenuItem("Cola de Pacientes");
        itemCola.setAccelerator(KeyStroke.getKeyStroke("control Q"));
        itemCola.addActionListener(e -> abrirColaDoctor());
        menuConsultas.add(itemDoctores);
        JMenuItem itemRegDoctor = new JMenuItem("Registrar Doctor");
        itemRegDoctor.setAccelerator(KeyStroke.getKeyStroke("control R"));
        itemRegDoctor.addActionListener(e -> MainFrame.agregarInternalFrame(new FrmRegistroDoctor()));
        menuConsultas.add(itemRegDoctor);
        menuConsultas.add(itemCaniles);
        menuConsultas.addSeparator();
        menuConsultas.add(itemCola);

        menuConsultas.addSeparator();
        JMenuItem itemHistorial = new JMenuItem("Historial Clinico");
        itemHistorial.setAccelerator(KeyStroke.getKeyStroke("control H"));
        itemHistorial.addActionListener(e -> abrirHistorialClinico());
        menuConsultas.add(itemHistorial);

        // Menu Herramientas
        JMenu menuHerramientas = new JMenu("Herramientas");
        menuHerramientas.setMnemonic('H');
        JMenuItem itemVerificar = new JMenuItem("Verificar Tratamientos");
        itemVerificar.addActionListener(e -> {
            SistemaData.verificarTratamientos();
            actualizarStatusBar();
            JOptionPane.showMessageDialog(this, "Tratamientos verificados correctamente.", "Verificacion", JOptionPane.INFORMATION_MESSAGE);
        });
        JMenuItem itemRefrescar = new JMenuItem("Refrescar Datos");
        itemRefrescar.setAccelerator(KeyStroke.getKeyStroke("F5"));
        itemRefrescar.addActionListener(e -> {
            SistemaData.cargarDesdeFichero();
            actualizarStatusBar();
            JOptionPane.showMessageDialog(this, "Datos recargados correctamente.", "Refrescar", JOptionPane.INFORMATION_MESSAGE);
        });
        JMenuItem itemReportes = new JMenuItem("Generar Reportes PDF");
        itemReportes.setAccelerator(KeyStroke.getKeyStroke("control P"));
        itemReportes.addActionListener(e -> MainFrame.agregarInternalFrame(new FrmReportes()));
        menuHerramientas.add(itemVerificar);
        menuHerramientas.add(itemRefrescar);
        menuHerramientas.addSeparator();
        menuHerramientas.add(itemReportes);

        // Menu Ayuda
        JMenu menuAyuda = new JMenu("Ayuda");
        menuAyuda.setMnemonic('Y');
        JMenuItem itemAcerca = new JMenuItem("Acerca de...");
        itemAcerca.addActionListener(e -> new FrmAcercaDe(this).setVisible(true));
        JMenuItem itemManual = new JMenuItem("Manual de Usuario");
        itemManual.setAccelerator(KeyStroke.getKeyStroke("F1"));
        itemManual.addActionListener(e -> mostrarManual());
        menuAyuda.add(itemAcerca);
        menuAyuda.add(itemManual);

        menuBar.add(menuArchivo);
        menuBar.add(menuConsultas);
        menuBar.add(menuHerramientas);
        menuBar.add(menuAyuda);
    }

    private void crearToolBar() {
        toolBar = new JToolBar();
        toolBar.setFloatable(false);
        toolBar.setBackground(new Color(255, 255, 255));
        toolBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));
        toolBar.setRollover(true);

        toolBar.add(crearBotonToolbar("N", "Nuevo Paciente", new Color(0, 180, 220), e -> abrirRegistro()));
        toolBar.addSeparator(new Dimension(5, 0));
        toolBar.add(crearBotonToolbar("D", "Doctores", new Color(0, 150, 200), e -> abrirDoctores()));
        toolBar.addSeparator(new Dimension(5, 0));
        toolBar.add(crearBotonToolbar("Dr", "Registrar Doctor", new Color(0, 180, 150), e -> MainFrame.agregarInternalFrame(new FrmRegistroDoctor())));
        toolBar.addSeparator(new Dimension(5, 0));
        toolBar.add(crearBotonToolbar("C", "Caniles", new Color(200, 180, 0), e -> abrirCaniles()));
        toolBar.addSeparator(new Dimension(5, 0));
        toolBar.add(crearBotonToolbar("R", "Reportes", new Color(100, 180, 100), e -> MainFrame.agregarInternalFrame(new FrmReportes())));
        toolBar.addSeparator(new Dimension(5, 0));
        toolBar.add(crearBotonToolbar("?", "Ayuda", new Color(100, 180, 100), e -> mostrarManual()));
        toolBar.addSeparator(new Dimension(5, 0));
        toolBar.add(crearBotonToolbar("X", "Salir", new Color(220, 80, 80), e -> System.exit(0)));
    }

    private JButton crearBotonToolbar(String letra, String tooltip, Color color, java.awt.event.ActionListener action) {
        JButton btn = new JButton();
        btn.setToolTipText(tooltip);
        btn.setPreferredSize(new Dimension(70, 50));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        btn.setBackground(new Color(245, 245, 245));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);
        contenido.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblIcono = new JLabel(letra);
        lblIcono.setFont(new Font("Segoe UI Black", Font.BOLD, 22));
        lblIcono.setForeground(color);
        lblIcono.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblTexto = new JLabel(tooltip);
        lblTexto.setFont(new Font("Segoe UI", Font.PLAIN, 9));
        lblTexto.setForeground(new Color(80, 80, 80));
        lblTexto.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenido.add(lblIcono);
        contenido.add(Box.createVerticalStrut(2));
        contenido.add(lblTexto);

        btn.setLayout(new BorderLayout());
        btn.add(contenido, BorderLayout.CENTER);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(230, 240, 250));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(245, 245, 245));
            }
        });

        btn.addActionListener(action);
        return btn;
    }

    private void crearStatusBar() {
        statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(new Color(51, 51, 51));
        statusBar.setBorder(new EmptyBorder(4, 10, 4, 10));
        statusBar.setPreferredSize(new Dimension(0, 28));

        JPanel panelIzq = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelIzq.setOpaque(false);
        lblEstado = new JLabel("Sistema listo");
        lblEstado.setForeground(new Color(0, 204, 0));
        lblEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelIzq.add(lblEstado);

        JPanel panelCentro = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        panelCentro.setOpaque(false);
        lblPacientes = new JLabel("Pacientes: 0");
        lblPacientes.setForeground(Color.WHITE);
        lblPacientes.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDoctores = new JLabel("Doctores: " + SistemaData.listaDoctores.size());
        lblDoctores.setForeground(Color.WHITE);
        lblDoctores.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        panelCentro.add(lblPacientes);
        panelCentro.add(Box.createHorizontalStrut(15));
        panelCentro.add(lblDoctores);

        JPanel panelDer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelDer.setOpaque(false);
        lblFecha = new JLabel();
        lblFecha.setForeground(new Color(180, 180, 180));
        lblFecha.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        actualizarFecha();
        panelDer.add(lblFecha);

        statusBar.add(panelIzq, BorderLayout.WEST);
        statusBar.add(panelCentro, BorderLayout.CENTER);
        statusBar.add(panelDer, BorderLayout.EAST);
    }

    private void actualizarFecha() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        lblFecha.setText(sdf.format(new Date()));
    }

    public static void actualizarStatusBar() {
        int pacientesActivos = 0;
        for (Modelo.Paciente p : SistemaData.listaPacientes) {
            if (!p.isDadoDeAlta()) pacientesActivos++;
        }
        lblPacientes.setText("Pacientes: " + pacientesActivos);
        lblDoctores.setText("Doctores: " + SistemaData.listaDoctores.size());
    }

    public static void mostrarMenu(boolean visible) {
        menuBar.setVisible(visible);
        toolBar.setVisible(visible);
        statusBar.setVisible(visible);
        if (visible) actualizarStatusBar();
    }

    public static JDesktopPane getDesktopPane() {
        return desktopPane;
    }

    private static void centrarInternalFrame(JInternalFrame frame) {
        SwingUtilities.invokeLater(() -> {
            int dw = desktopPane.getWidth();
            int dh = desktopPane.getHeight();
            int fw = frame.getWidth();
            int fh = frame.getHeight();
            frame.setLocation((dw - fw) / 2, (dh - fh) / 2);
        });
    }

    public static void agregarInternalFrame(JInternalFrame frame) {
        desktopPane.add(frame);
        frame.setSize(Math.min(frame.getPreferredSize().width, desktopPane.getWidth() - 40),
                      Math.min(frame.getPreferredSize().height, desktopPane.getHeight() - 40));
        centrarInternalFrame(frame);
        frame.setVisible(true);
        frame.toFront();
        try {
            frame.setSelected(true);
        } catch (Exception e) {}
    }

    public static void cerrarYAgregar(JInternalFrame actual, JInternalFrame nuevo) {
        actual.dispose();
        desktopPane.add(nuevo);
        nuevo.setSize(Math.min(nuevo.getPreferredSize().width, desktopPane.getWidth() - 40),
                      Math.min(nuevo.getPreferredSize().height, desktopPane.getHeight() - 40));
        centrarInternalFrame(nuevo);
        nuevo.setVisible(true);
        mostrarMenu(true);
        actualizarStatusBar();
    }

    private void abrirRegistro() {
        FrmRegistro frm = new FrmRegistro();
        agregarInternalFrame(frm);
    }

    private void abrirDoctores() {
        FrmListaDoctores frm = new FrmListaDoctores();
        agregarInternalFrame(frm);
    }

    private void abrirCaniles() {
        FrmControlCaniles frm = new FrmControlCaniles();
        agregarInternalFrame(frm);
    }

    private void abrirHistorialClinico() {
        if (SistemaData.listaPacientes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay pacientes registrados.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String[] nombres = new String[SistemaData.listaPacientes.size()];
        for (int i = 0; i < SistemaData.listaPacientes.size(); i++) {
            Paciente p = SistemaData.listaPacientes.get(i);
            nombres[i] = p.getNombreMascota() + " (" + p.getDueno().getNombre() + ")";
        }
        String seleccion = (String) JOptionPane.showInputDialog(
            this,
            "Seleccione un paciente para ver su historial clinico:",
            "Historial Clinico",
            JOptionPane.QUESTION_MESSAGE,
            null,
            nombres,
            nombres[0]
        );
        if (seleccion != null) {
            for (int i = 0; i < nombres.length; i++) {
                if (nombres[i].equals(seleccion)) {
                    agregarInternalFrame(new FrmObservaciones(SistemaData.listaPacientes.get(i)));
                    break;
                }
            }
        }
    }

    private void abrirColaDoctor() {
        if (SistemaData.listaDoctores.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay doctores registrados.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String[] nombres = new String[SistemaData.listaDoctores.size()];
        for (int i = 0; i < SistemaData.listaDoctores.size(); i++) {
            Doctor doc = SistemaData.listaDoctores.get(i);
            nombres[i] = doc.getNombre() + " - " + doc.getEspecialidad();
        }
        String seleccion = (String) JOptionPane.showInputDialog(
            this,
            "Seleccione un doctor:",
            "Cola de Pacientes",
            JOptionPane.QUESTION_MESSAGE,
            null,
            nombres,
            nombres[0]
        );
        if (seleccion != null) {
            int idx = -1;
            for (int i = 0; i < nombres.length; i++) {
                if (nombres[i].equals(seleccion)) {
                    idx = i;
                    break;
                }
            }
            if (idx >= 0) {
                FrmColaDoctor frm = new FrmColaDoctor(SistemaData.listaDoctores.get(idx));
                agregarInternalFrame(frm);
            }
        }
    }

    private void mostrarManual() {
        String mensaje = "MANUAL DE USUARIO - Patas Al Dia v1.0\n\n"
            + "1. INICIO DE SESION\n"
            + "   Usuario: admin   Contrasena: 1234\n\n"
            + "2. REGISTRO DE PACIENTES\n"
            + "   Complete los datos de la mascota y el dueño.\n"
            + "   El sistema asigna automaticamente un canil y un doctor.\n\n"
            + "3. CONSULTAS\n"
            + "   - Doctores: Consulta la lista de doctores y sus colas.\n"
            + "   - Caniles: Ver el estado de los 10 caniles.\n"
            + "   - Cola de Pacientes: Seleccione un doctor para ver su cola.\n\n"
            + "4. HERRAMIENTAS\n"
            + "   - Verificar Tratamientos: Revisa tratamientos finalizados.\n"
            + "   - Refrescar Datos: Recarga datos desde el archivo.\n"
            + "   - Generar Reportes PDF: Exporta reportes a formato PDF.\n\n"
            + "5. REPORTES DISPONIBLES\n"
            + "   - Pacientes: Lista completa con filtros.\n"
            + "   - Doctores: Lista y carga de trabajo.\n"
            + "   - Caniles: Estado del pabellon.\n"
            + "   - Tratamientos: Estado actual.\n"
            + "   - Altas: Pacientes dados de alta.\n"
            + "   - Estadistico: Dashboard con estadisticas.\n\n"
            + "6. ATAJOS DE TECLADO\n"
            + "   Ctrl+N: Nuevo Paciente\n"
            + "   Ctrl+D: Doctores\n"
            + "   Ctrl+K: Caniles\n"
            + "   Ctrl+Q: Cola de Pacientes\n"
            + "   Ctrl+P: Generar Reportes\n"
            + "   F5: Refrescar Datos\n"
            + "   F1: Esta ayuda";
        JTextArea textArea = new JTextArea(mensaje);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        textArea.setBackground(new Color(250, 250, 250));
        textArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Manual de Usuario", JOptionPane.INFORMATION_MESSAGE);
    }
}
