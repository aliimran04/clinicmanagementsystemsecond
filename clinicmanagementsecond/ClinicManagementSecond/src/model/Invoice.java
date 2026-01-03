package model;

public class Invoice {
    private int id;
    private int patientId;
    private String patientName;
    private double consultationFee;
    private double serviceFee;
    private double tax;
    private double total;

    public static final double CONSULTATION_FEE = 20.00;

    public Invoice(int patientId, String patientName, double serviceFee) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.consultationFee = CONSULTATION_FEE;
        this.serviceFee = serviceFee;
        calculateTotal();
    }

    private void calculateTotal() {
        double subTotal = consultationFee + serviceFee;
        tax = subTotal * 0.06; // 6% SST
        total = subTotal + tax;
    }

    // getters
    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public double getConsultationFee() { return consultationFee; }
    public double getServiceFee() { return serviceFee; }
    public double getTax() { return tax; }
    public double getTotal() { return total; }
}
