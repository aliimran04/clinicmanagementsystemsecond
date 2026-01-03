package view;

import javax.swing.*;
import java.awt.*;
import javax.swing.plaf.basic.BasicButtonUI;

public class MainMenu extends JFrame {

    private JPanel contentPanel;

    // Theme colors
    private final Color SIDEBAR_BG = new Color(70, 130, 180);   // Steel Blue
    private final Color BTN_BG = new Color(90, 155, 210);      // Button Blue
    private final Color CONTENT_BG = new Color(244, 248, 251); // Soft white-blue

    public MainMenu() {
        setTitle("Clinic Management System");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900,600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JSplitPane splitPane = new JSplitPane();
        splitPane.setDividerSize(1);
        splitPane.setDividerLocation(200);
        splitPane.setBorder(null);

        splitPane.setLeftComponent(buildSidebar());
        splitPane.setRightComponent(buildContent());

        add(splitPane);
        setVisible(true);
    }

    /* ================= SIDEBAR ================= */
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setLayout(new BorderLayout());
        sidebar.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel title = new JLabel("CLINIC");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(10,5,20,5));

        JPanel menu = new JPanel(new GridLayout(0,1,0,8));
        menu.setBackground(SIDEBAR_BG);

        JButton btnPatients = createMenuButton("Patients");
        JButton btnAppointments = createMenuButton("Appointments");
        JButton btnDoctors = createMenuButton("Doctors");
        JButton btnInvoices = createMenuButton("Invoices");

        menu.add(btnPatients);
        menu.add(btnAppointments);
        menu.add(btnDoctors);
        menu.add(btnInvoices);

        sidebar.add(title, BorderLayout.NORTH);
        sidebar.add(menu, BorderLayout.CENTER);

        /* ===== actions ===== */
        btnPatients.addActionListener(e -> setContent(new PatientList()));
        btnAppointments.addActionListener(e -> setContent(new AppointmentList()));
        btnDoctors.addActionListener(e -> setContent(new DoctorList()));
        btnInvoices.addActionListener(e -> setContent(new InvoiceForm()));

        return sidebar;
    }


    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);

        btn.setUI(new BasicButtonUI());

        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(true);
        btn.setOpaque(true);

        Color normal = Color.WHITE;
        Color hover  = new Color(79, 195, 247);

        btn.setBackground(normal);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBorder(BorderFactory.createEmptyBorder(12,15,12,15));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(hover);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(normal);
            }
        });

        return btn;
    }



    /* ================= CONTENT ================= */
    private JPanel buildContent() {
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(CONTENT_BG);

        JLabel welcome = new JLabel("Welcome to Clinic Management System");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcome.setHorizontalAlignment(SwingConstants.CENTER);

        contentPanel.add(welcome, BorderLayout.CENTER);
        return contentPanel;
    }

    private void setContent(JComponent comp) {
        contentPanel.removeAll();
        contentPanel.add(comp, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    /* ================= MAIN ================= */
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(MainMenu::new);
    }
}
