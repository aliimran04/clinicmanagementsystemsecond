package model;

public class Doctor {

    private int id;
    private String name;
    private String specialty;
    private String phone;
    private String email;

    // ===== CONSTRUCTOR =====
    public Doctor() {}

    // ADD
    public Doctor(String name, String specialty, String phone, String email) {
        this.name = name;
        this.specialty = specialty;
        this.phone = phone;
        this.email = email;
    }

    // READ / EDIT
    public Doctor(int id, String name, String specialty, String phone, String email) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.phone = phone;
        this.email = email;
    }

    // ===== GETTER =====
    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialty() { return specialty; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    // ===== SETTER =====
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }

    // ===== UI DISPLAY ONLY =====
    @Override
    public String toString() {
        return name; // AppointmentForm guna NAME sahaja
    }
}
