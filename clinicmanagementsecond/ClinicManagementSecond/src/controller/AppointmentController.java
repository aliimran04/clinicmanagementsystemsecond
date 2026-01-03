package controller;

import model.Appointment;
import model.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class AppointmentController {

    public static boolean add(Appointment a) {
        String sql = """
            INSERT INTO appointments (patient_id, doctor_id, appointment_date, remarks)
            VALUES (?,?,?,?)
        """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setTimestamp(3, new Timestamp(a.getAppointmentDate().getTime()));
            ps.setString(4, a.getRemarks());
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public static ArrayList<Appointment> getAll(String keyword) {
        ArrayList<Appointment> list = new ArrayList<>();
        String sql = """
            SELECT a.id,
                   p.id AS patient_id, p.name AS patient_name,
                   d.id AS doctor_id, d.name AS doctor_name,
                   a.appointment_date, a.remarks
            FROM appointments a
            JOIN patients p ON a.patient_id = p.id
            JOIN doctors d ON a.doctor_id = d.id
            WHERE a.deleted_at IS NULL
              AND (p.name LIKE ? OR d.name LIKE ?)
            ORDER BY a.appointment_date DESC
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String q = "%" + keyword + "%";
            ps.setString(1, q);
            ps.setString(2, q);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Appointment(
                        rs.getInt("id"),
                        rs.getInt("patient_id"),
                        rs.getString("patient_name"),
                        rs.getInt("doctor_id"),
                        rs.getString("doctor_name"),
                        rs.getTimestamp("appointment_date"),
                        rs.getString("remarks")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public static boolean update(Appointment a) {
        String sql = """
            UPDATE appointments
            SET patient_id=?, doctor_id=?, appointment_date=?, remarks=?
            WHERE id=?
        """;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setTimestamp(3, new Timestamp(a.getAppointmentDate().getTime()));
            ps.setString(4, a.getRemarks());
            ps.setInt(5, a.getId());
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public static boolean delete(int id) {
        String sql = "UPDATE appointments SET deleted_at = NOW() WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }
}
