package view;

import controller.PatientController;
import model.Patient;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class PatientForm extends JDialog {
    private JTextField txtName, txtIc, txtPhone;
    private JTextArea txtAddress;
    private JButton btnSave, btnCancel;
    private Patient editingPatient = null;

    public PatientForm(JFrame parent) {
        super(parent, "Patient Form", true);
        setSize(450, 450);
        setLocationRelativeTo(parent);
        setUndecorated(false);
        setLayout(new BorderLayout());

        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        mainPanel.setBackground(new Color(245, 247, 250));

        // Header
        JLabel header = new JLabel("Patient Registration", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.setForeground(new Color(45, 80, 150));
        mainPanel.add(header, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(245,247,250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(20);
        txtName.setBorder(new LineBorder(new Color(180,180,180), 1, true));
        formPanel.add(txtName, gbc);

        // IC
        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("IC Number:"), gbc);
        gbc.gridx = 1;
        txtIc = new JTextField(20);
        txtIc.setBorder(new LineBorder(new Color(180,180,180), 1, true));
        formPanel.add(txtIc, gbc);

        // Phone
        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        txtPhone = new JTextField(20);
        txtPhone.setBorder(new LineBorder(new Color(180,180,180), 1, true));
        formPanel.add(txtPhone, gbc);

        // Address
        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        txtAddress = new JTextArea(3,20);
        txtAddress.setBorder(new LineBorder(new Color(180,180,180),1,true));
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);
        formPanel.add(new JScrollPane(txtAddress), gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Buttons panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT,10,10));
        btnPanel.setBackground(new Color(245,247,250));
        btnSave = createButton("Save", new Color(30,120,200));
        btnCancel = createButton("Cancel", new Color(180,180,180));

        btnPanel.add(btnSave);
        btnPanel.add(btnCancel);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        // Action listeners
        btnSave.addActionListener(e -> savePatient());
        btnCancel.addActionListener(e -> dispose());

        add(mainPanel);
    }

    private JButton createButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setForeground(new Color(30, 60, 120));
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(bg.darker()); }
            public void mouseExited(MouseEvent e) { btn.setBackground(bg); }
        });
        return btn;
    }

    public void setEditingPatient(Patient p) {
        this.editingPatient = p;
        if(p != null){
            txtName.setText(p.getName());
            txtIc.setText(p.getIc());
            txtPhone.setText(p.getPhone());
            txtAddress.setText(p.getAddress());
        }
    }

    private void savePatient() {
        String name = txtName.getText().trim();
        if(name.isEmpty()){ JOptionPane.showMessageDialog(this,"Name required"); return; }
        String ic = txtIc.getText().trim();
        String phone = txtPhone.getText().trim();
        String address = txtAddress.getText().trim();

        if(editingPatient==null){
            Patient p = new Patient(name, ic, phone, address);
            boolean ok = PatientController.addPatient(p);
            if(ok){ JOptionPane.showMessageDialog(this,"Patient added"); dispose(); }
            else JOptionPane.showMessageDialog(this,"Add failed");
        }else{
            editingPatient.setName(name);
            editingPatient.setIc(ic);
            editingPatient.setPhone(phone);
            editingPatient.setAddress(address);
            boolean ok = PatientController.updatePatient(editingPatient);
            if(ok){ JOptionPane.showMessageDialog(this,"Patient updated"); dispose(); }
            else JOptionPane.showMessageDialog(this,"Update failed");
        }
    }
}
