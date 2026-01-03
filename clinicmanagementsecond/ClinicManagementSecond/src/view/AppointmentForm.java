package view;

import controller.AppointmentController;
import model.Appointment;
import model.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

public class AppointmentForm extends JDialog {

    private JComboBox<String> cbPatient, cbDoctor;
    private JSpinner dateSpinner;
    private JTextArea txtRemarks;
    private Appointment editingAppointment;

    private Map<String,Integer> patientMap = new LinkedHashMap<>();
    private Map<String,Integer> doctorMap = new LinkedHashMap<>();

    public AppointmentForm(JFrame parent) {
        super(parent, "Appointment Form", true);
        setSize(450, 450);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10,10));

        loadPatients();
        loadDoctors();

        JPanel main = new JPanel(new BorderLayout(10,10));
        main.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("Appointment Registration", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(new Color(45, 80, 150));
        main.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(4,2,10,10));

        cbPatient = new JComboBox<>(patientMap.keySet().toArray(new String[0]));
        cbDoctor = new JComboBox<>(doctorMap.keySet().toArray(new String[0]));

        dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd HH:mm"));

        txtRemarks = new JTextArea(3,20);

        form.add(new JLabel("Patient:")); form.add(cbPatient);
        form.add(new JLabel("Doctor:")); form.add(cbDoctor);
        form.add(new JLabel("Date & Time:")); form.add(dateSpinner);
        form.add(new JLabel("Remarks:")); form.add(new JScrollPane(txtRemarks));

        main.add(form, BorderLayout.CENTER);

        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");

        btnSave.addActionListener(e -> save());
        btnCancel.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.add(btnSave);
        btnPanel.add(btnCancel);

        main.add(btnPanel, BorderLayout.SOUTH);
        add(main);
    }

    private void loadPatients() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT id, name FROM patients WHERE deleted_at IS NULL"
             )) {
            while (rs.next()) {
                patientMap.put(rs.getString("name"), rs.getInt("id"));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadDoctors() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT id, name FROM doctors"
             )) {
            while (rs.next()) {
                doctorMap.put(rs.getString("name"), rs.getInt("id"));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void setEditingAppointment(Appointment a) {
        this.editingAppointment = a;
        cbPatient.setSelectedItem(a.getPatientName());
        cbDoctor.setSelectedItem(a.getDoctorName());
        dateSpinner.setValue(a.getAppointmentDate());
        txtRemarks.setText(a.getRemarks());
    }

    private void save() {
        int patientId = patientMap.get(cbPatient.getSelectedItem().toString());
        int doctorId = doctorMap.get(cbDoctor.getSelectedItem().toString());
        Date date = (Date) dateSpinner.getValue();
        String remarks = txtRemarks.getText();

        boolean ok;
        if (editingAppointment == null) {
            ok = AppointmentController.add(
                    new Appointment(patientId, doctorId, date, remarks)
            );
        } else {
            editingAppointment.setPatientId(patientId);
            editingAppointment.setDoctorId(doctorId);
            editingAppointment.setAppointmentDate(date);
            editingAppointment.setRemarks(remarks);
            ok = AppointmentController.update(editingAppointment);
        }

        if (ok) {
            JOptionPane.showMessageDialog(this, "Saved successfully");
            dispose();
        }
    }
}
