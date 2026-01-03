package view;

import controller.DoctorController;
import model.Doctor;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DoctorForm extends JDialog {

    private JTextField txtName, txtSpecialty, txtPhone, txtEmail;
    private JButton btnSave, btnCancel;
    private Doctor editingDoctor = null;

    public DoctorForm(JFrame parent) {
        super(parent, "Doctor Form", true);
        setSize(450, 450);
        setLocationRelativeTo(parent);
        setUndecorated(false);
        setLayout(new BorderLayout());

        // Main panel with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10,10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        mainPanel.setBackground(new Color(245, 247, 250));

        // Header
        JLabel header = new JLabel("Doctor Registration", SwingConstants.CENTER);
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
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(20);
        txtName.setBorder(new LineBorder(new Color(180,180,180), 1, true));
        formPanel.add(txtName, gbc);

        // Specialty
        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("Specialty:"), gbc);
        gbc.gridx = 1;
        txtSpecialty = new JTextField(20);
        txtSpecialty.setBorder(new LineBorder(new Color(180,180,180), 1, true));
        formPanel.add(txtSpecialty, gbc);

        // Phone
        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        txtPhone = new JTextField(20);
        txtPhone.setBorder(new LineBorder(new Color(180,180,180), 1, true));
        formPanel.add(txtPhone, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy++;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(20);
        txtEmail.setBorder(new LineBorder(new Color(180,180,180), 1, true));
        formPanel.add(txtEmail, gbc);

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
        btnSave.addActionListener(e -> saveDoctor());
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

    public void setEditingDoctor(Doctor d) {
        this.editingDoctor = d;
        if(d != null){
            txtName.setText(d.getName());
            txtSpecialty.setText(d.getSpecialty() == null ? "" : d.getSpecialty());
            txtPhone.setText(d.getPhone() == null ? "" : d.getPhone());
            txtEmail.setText(d.getEmail() == null ? "" : d.getEmail());
        }
    }

    private void saveDoctor() {
        try {
            // Validation
            String name = txtName.getText().trim();
            String specialty = txtSpecialty.getText().trim();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();

            if(name.isEmpty()) throw new Exception("Name is required");
            if(specialty.isEmpty()) throw new Exception("Specialty is required");
            if(phone.isEmpty()) throw new Exception("Phone is required");
            if(email.isEmpty()) throw new Exception("Email is required");

            boolean ok;
            if(editingDoctor==null){
                Doctor d = new Doctor(name,specialty,phone,email);
                ok = DoctorController.addDoctor(d);
                if(ok) JOptionPane.showMessageDialog(this,"Doctor added");
                else JOptionPane.showMessageDialog(this,"Add failed");
            }else{
                editingDoctor.setName(name);
                editingDoctor.setSpecialty(specialty);
                editingDoctor.setPhone(phone);
                editingDoctor.setEmail(email);
                ok = DoctorController.updateDoctor(editingDoctor);
                if(ok) JOptionPane.showMessageDialog(this,"Doctor updated");
                else JOptionPane.showMessageDialog(this,"Update failed");
            }

            if(ok) dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }
}
