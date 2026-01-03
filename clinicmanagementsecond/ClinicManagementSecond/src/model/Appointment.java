package model;

import java.util.Date;

public class Appointment {

    private int id;
    private int patientId;
    private String patientName;
    private int doctorId;
    private String doctorName;
    private Date appointmentDate;
    private String remarks;

    // ===== ADD =====
    public Appointment(int patientId, int doctorId, Date appointmentDate, String remarks) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.remarks = remarks;
    }

    // ===== LIST / EDIT =====
    public Appointment(int id, int patientId, String patientName,
                       int doctorId, String doctorName,
                       Date appointmentDate, String remarks) {
        this.id = id;
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
        this.remarks = remarks;
    }

    // ===== GETTER =====
    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public int getDoctorId() { return doctorId; }
    public String getDoctorName() { return doctorName; }
    public Date getAppointmentDate() { return appointmentDate; }
    public String getRemarks() { return remarks; }

    // ===== SETTER =====
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public void setAppointmentDate(Date appointmentDate) { this.appointmentDate = appointmentDate; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
