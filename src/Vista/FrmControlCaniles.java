package Vista;

import Controlador.SistemaData;
import Modelo.Canil;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public class FrmControlCaniles extends javax.swing.JInternalFrame {

    private JTable tblCaniles;
    private JButton btnRefrescar;
    private JButton btnCerrar;
    private JLabel lblOcupados;
    private JLabel lblTitulo;
    private JLabel lblInfo;

    public FrmControlCaniles() {
        super("Control de Caniles", true, true, true, true);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        initComponents();
        setSize(1050, 450);
        actualizarTabla();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panelPrincipal.setBackground(new Color(240, 245, 250));

        lblTitulo = new JLabel("Control de Caniles", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI Black", Font.BOLD, 36));
        lblTitulo.setForeground(new Color(204, 204, 0));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        tblCaniles = new JTable();
        tblCaniles.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblCaniles.setRowHeight(28);
        tblCaniles.setGridColor(new Color(200, 210, 220));
        tblCaniles.setSelectionBackground(new Color(70, 130, 180));
        tblCaniles.setSelectionForeground(Color.WHITE);
        tblCaniles.setShowGrid(true);
        tblCaniles.setIntercellSpacing(new java.awt.Dimension(1, 1));

        JTableHeader header = tblCaniles.getTableHeader();
        header.setFont(new Font("Segoe UI Black", Font.BOLD, 13));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new java.awt.Dimension(header.getPreferredSize().width, 32));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tblCaniles.getColumnCount(); i++) {
            tblCaniles.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(tblCaniles);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2));
        panelPrincipal.add(scrollPane, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new GridBagLayout());
        panelInferior.setBackground(new Color(240, 245, 250));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;

        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.X_AXIS));
        panelIzquierdo.setBackground(new Color(240, 245, 250));

        lblOcupados = new JLabel("Ocupados: 0 / 10");
        lblOcupados.setFont(new Font("Segoe UI Black", Font.BOLD, 14));
        lblOcupados.setForeground(new Color(51, 51, 255));

        panelIzquierdo.add(lblOcupados);
        panelIzquierdo.add(Box.createHorizontalStrut(15));

        lblInfo = new JLabel("  ¿Quieres aumentar mas caniles?");
        lblInfo.setIcon(crearIconoInfo());
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblInfo.setForeground(new Color(70, 130, 180));
        lblInfo.setToolTipText("Para agregar mas caniles, consulte con la encargada de area");
        lblInfo.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblInfo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(
                    FrmControlCaniles.this,
                    "Si desea agregar mas caniles, comuniquese con la encargada de area.",
                    "Informacion",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        panelIzquierdo.add(lblInfo);

        gbc.gridx = 0;
        gbc.weightx = 1.0;
        panelInferior.add(panelIzquierdo, gbc);

        JPanel panelDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelDerecho.setBackground(new Color(240, 245, 250));

        btnRefrescar = new JButton("Refrescar");
        btnRefrescar.setFont(new Font("Segoe UI Black", Font.BOLD, 18));
        btnRefrescar.setBackground(new Color(204, 255, 255));
        btnRefrescar.setFocusPainted(false);
        btnRefrescar.addActionListener(this::btnRefrescarActionPerformed);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setFont(new Font("Segoe UI Black", Font.BOLD, 18));
        btnCerrar.setBackground(new Color(255, 204, 204));
        btnCerrar.setFocusPainted(false);
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);

        panelDerecho.add(btnRefrescar);
        panelDerecho.add(btnCerrar);

        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panelInferior.add(panelDerecho, gbc);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);
    }

    private void btnRefrescarActionPerformed(java.awt.event.ActionEvent evt) {
        SistemaData.verificarTratamientos();
        actualizarTabla();
    }

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void actualizarTabla() {
        DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Numero", "Tamano", "Disponible", "Paciente"},
            0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        int ocupados = 0;
        for (Canil c : SistemaData.pabellonCaniles) {
            String paciente = c.getPacienteActual() != null ? c.getPacienteActual().getNombreMascota() : "-";
            modelo.addRow(new Object[]{
                c.getNumeroCanil(),
                c.getTamano(),
                c.isDisponible() ? "Si" : "No",
                paciente
            });
            if (!c.isDisponible()) ocupados++;
        }
        tblCaniles.setModel(modelo);
        lblOcupados.setText("Ocupados: " + ocupados + " / " + SistemaData.pabellonCaniles.length);
    }

    private ImageIcon crearIconoInfo() {
        int size = 22;
        BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(new Color(70, 130, 180));
        g2.fillOval(0, 0, size, size);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 15));
        g2.drawString("i", 7, 17);

        g2.dispose();
        return new ImageIcon(img);
    }
}
