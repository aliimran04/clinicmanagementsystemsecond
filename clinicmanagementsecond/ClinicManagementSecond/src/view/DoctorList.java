package view;

import controller.DoctorController;
import model.Doctor;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class DoctorList extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtSearch;
    private JButton btnAdd, btnEdit, btnDelete, btnRefresh, btnSearch;

    private ArrayList<Doctor> currentList = new ArrayList<>();

    public DoctorList() {

        setLayout(new BorderLayout(8, 8));
        setBackground(new Color(245, 247, 250));

        /* ================= TITLE BAR ================= */
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(70, 130, 180));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel lblTitle = new JLabel("Doctors");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));

        titlePanel.add(lblTitle, BorderLayout.WEST);
        add(titlePanel, BorderLayout.NORTH);

        /* ================= TOP BAR ================= */
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        top.setBackground(new Color(245, 247, 250));

        txtSearch = new JTextField(20);
        btnSearch = new JButton("Search");
        btnAdd = new JButton("Add");
        btnEdit = new JButton("Edit");
        btnDelete = new JButton("Delete");
        btnRefresh = new JButton("Refresh");

        top.add(new JLabel("Search:"));
        top.add(txtSearch);
        top.add(btnSearch);
        top.add(btnAdd);
        top.add(btnEdit);
        top.add(btnDelete);
        top.add(btnRefresh);

        JPanel topWrapper = new JPanel(new BorderLayout());
        topWrapper.setBackground(new Color(245, 247, 250));
        topWrapper.add(top, BorderLayout.WEST);

        add(topWrapper, BorderLayout.CENTER);

        /* ================= TABLE MODEL ================= */
        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Specialty", "Phone", "Email"}, 0
        ) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        /* ================= TABLE ================= */
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setGridColor(new Color(220, 220, 220));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(184, 207, 229));
        table.setSelectionForeground(Color.BLACK);

        /* ================= HEADER STYLE ================= */
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                JLabel lbl = (JLabel) super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                lbl.setBackground(new Color(230, 233, 237));
                lbl.setForeground(new Color(60, 60, 60));
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setBorder(BorderFactory.createMatteBorder(
                        0, 0, 1, 1, new Color(200, 200, 200)
                ));
                lbl.setOpaque(true);

                return lbl;
            }
        });

        /* ================= ROW STRIPES ================= */
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0
                            ? Color.WHITE
                            : new Color(245, 247, 250));
                }
                return c;
            }
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        add(sp, BorderLayout.SOUTH);

        /* ================= ACTIONS ================= */
        btnSearch.addActionListener(e -> loadTable(txtSearch.getText().trim()));

        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadTable("");
        });

        btnAdd.addActionListener(e -> {
            DoctorForm df = new DoctorForm(
                    (JFrame) SwingUtilities.getWindowAncestor(this)
            );
            df.setVisible(true);
            loadTable("");
        });

        btnEdit.addActionListener(e -> openEdit());
        btnDelete.addActionListener(e -> delete());

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) openEdit();
            }
        });

        loadTable("");
    }

    /* ================= LOAD TABLE WITH SEARCH ================= */
    private void loadTable(String keyword) {
        tableModel.setRowCount(0);
        currentList = DoctorController.getAllDoctors();

        for (Doctor d : currentList) {
            if (keyword.isEmpty() ||
                d.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                (d.getSpecialty() != null && d.getSpecialty().toLowerCase().contains(keyword.toLowerCase())) ||
                (d.getPhone() != null && d.getPhone().toLowerCase().contains(keyword.toLowerCase())) ||
                (d.getEmail() != null && d.getEmail().toLowerCase().contains(keyword.toLowerCase()))
            ) {
                tableModel.addRow(new Object[]{
                        d.getId(),
                        d.getName(),
                        d.getSpecialty() == null ? "" : d.getSpecialty(),
                        d.getPhone() == null ? "" : d.getPhone(),
                        d.getEmail() == null ? "" : d.getEmail()
                });
            }
        }
    }

    /* ================= EDIT ================= */
    private void openEdit() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a record first");
            return;
        }

        Doctor d = currentList.get(row);

        DoctorForm df = new DoctorForm(
                (JFrame) SwingUtilities.getWindowAncestor(this)
        );
        df.setEditingDoctor(d);
        df.setVisible(true);
        loadTable("");
    }

    /* ================= DELETE ================= */
    private void delete() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        Doctor d = currentList.get(row);

        int c = JOptionPane.showConfirmDialog(
                this,
                "Confirm delete doctor?",
                "Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (c == JOptionPane.YES_OPTION) {
            if (DoctorController.softDeleteDoctor(d.getId())) {
                JOptionPane.showMessageDialog(this, "Doctor deleted");
                loadTable("");
            }
        }
    }
}
