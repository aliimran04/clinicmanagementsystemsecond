package controller;

import model.DBConnection;
import model.Doctor;

import java.sql.*;
import java.util.ArrayList;

public class DoctorController {

    // ================= CREATE =================
    public static boolean addDoctor(Doctor d) {
        String sql = """
            INSERT INTO doctors (name, specialty, phone, email)
            VALUES (?,?,?,?)
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialty());
            ps.setString(3, d.getPhone());
            ps.setString(4, d.getEmail());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= READ =================
    public static ArrayList<Doctor> getAllDoctors() {
        ArrayList<Doctor> list = new ArrayList<>();

        String sql = """
            SELECT id, name, specialty, phone, email
            FROM doctors
            WHERE deleted_at IS NULL
            ORDER BY name
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Doctor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialty"),
                        rs.getString("phone"),
                        rs.getString("email")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= UPDATE =================
    public static boolean updateDoctor(Doctor d) {
        String sql = """
            UPDATE doctors
            SET name=?, specialty=?, phone=?, email=?
            WHERE id=?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialty());
            ps.setString(3, d.getPhone());
            ps.setString(4, d.getEmail());
            ps.setInt(5, d.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= SOFT DELETE =================
    public static boolean softDeleteDoctor(int id) {
        String sql = "UPDATE doctors SET deleted_at = NOW() WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
