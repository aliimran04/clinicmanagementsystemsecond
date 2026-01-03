package model;

public class Patient {
	private int id;
	private String name;
	private String ic;
	private String phone;
	private String address;
	private String deletedAt; // store as String for simplicity (NULL if not deleted)
	
	
	public Patient(int id, String name, String ic, String phone, String address) {
	this.id = id;
	this.name = name;
	this.ic = ic;
	this.phone = phone;
	this.address = address;
	}


	public Patient(String name, String ic, String phone, String address) {
	this(0, name, ic, phone, address);
	}
	@Override
	public String toString() {
	    return name + " (ID: " + id + ")";
	}


	// getters & setters
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getIc() { return ic; }
	public void setIc(String ic) { this.ic = ic; }
	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }
	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }
	public String getDeletedAt() { return deletedAt; }
	public void setDeletedAt(String deletedAt) { this.deletedAt = deletedAt; }
}
