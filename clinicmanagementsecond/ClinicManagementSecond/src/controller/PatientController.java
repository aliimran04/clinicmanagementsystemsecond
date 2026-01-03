package controller;

import model.DBConnection;
import model.Patient;

import java.sql.*;
import java.util.ArrayList;


public class PatientController {
	// create
	public static boolean addPatient(Patient p) {
		String sql = "INSERT INTO patients(name, ic, phone, address) VALUES (?, ?, ?, ?);";
		try (Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, p.getName());
			ps.setString(2, p.getIc());
			ps.setString(3, p.getPhone());
			ps.setString(4, p.getAddress());
			int affected = ps.executeUpdate();
			if (affected > 0) {
			try (ResultSet rs = ps.getGeneratedKeys()) {
			if (rs.next()) p.setId(rs.getInt(1));
			}
			return true;
			}
			} catch (SQLException ex) {
			ex.printStackTrace();
			}
		return false;
	}
	
	// read/search
	public static ArrayList<Patient> searchPatients(String keyword) {
	ArrayList<Patient> list = new ArrayList<>();
	String sql = "SELECT id, name, ic, phone, address FROM patients WHERE deleted_at IS NULL "
	+ "AND (name LIKE ? OR ic LIKE ? OR phone LIKE ?) ORDER BY name LIMIT 200;";
	try (Connection con = DBConnection.getConnection();
	PreparedStatement ps = con.prepareStatement(sql)) {
	String q = "%" + keyword + "%";
	ps.setString(1, q);
	ps.setString(2, q);
	ps.setString(3, q);
	try (ResultSet rs = ps.executeQuery()) {
	while (rs.next()) {
	Patient p = new Patient(
	rs.getInt("id"),
	rs.getString("name"),
	rs.getString("ic"),
	rs.getString("phone"),
	rs.getString("address")
	);
	list.add(p);
	}
	}
	} catch (SQLException ex) {
	ex.printStackTrace();
	}
	return list;
	}
	
	// update
	public static boolean updatePatient(Patient p) {
	String sql = "UPDATE patients SET name=?, ic=?, phone=?, address=? WHERE id=?;";
	try (Connection con = DBConnection.getConnection();
	PreparedStatement ps = con.prepareStatement(sql)) {
	ps.setString(1, p.getName());
	ps.setString(2, p.getIc());
	ps.setString(3, p.getPhone());
	ps.setString(4, p.getAddress());
	ps.setInt(5, p.getId());
	return ps.executeUpdate() > 0;
	} catch (SQLException ex) {
	ex.printStackTrace();
	}
	return false;
	}
	
	// soft delete
	public static boolean softDeletePatient(int id) {
	String sql = "UPDATE patients SET deleted_at=NOW() WHERE id=?;";
	try (Connection con = DBConnection.getConnection();
	PreparedStatement ps = con.prepareStatement(sql)) {
	ps.setInt(1, id);
	return ps.executeUpdate() > 0;
	} catch (SQLException ex) {
	ex.printStackTrace();
	}
	return false;
	}


	}