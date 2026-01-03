package models;

import java.time.LocalDate;

public class Bill {
    private int id;
    private int patientId;
    private int doctorId;
    private double totalAmount;
    private LocalDate billingDate;

    // Default Constructor
    public Bill() {}

    // Constructor with ID (from database)
    public Bill(int id, int patientId, int doctorId, double totalAmount, LocalDate billingDate) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.totalAmount = totalAmount;
        this.billingDate = billingDate;
    }

    // Constructor for new bill creation
    public Bill(int patientId, int doctorId, double totalAmount, LocalDate billingDate) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.totalAmount = totalAmount;
        this.billingDate = billingDate;
    }

    // Getters
    public int getId() { return id; }
    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDate getBillingDate() { return billingDate; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public void setBillingDate(LocalDate billingDate) { this.billingDate = billingDate; }

    // Display formatted bill details
    @Override
    public String toString() {
        return "\nBill ID: " + id +
                "\nPatient ID: " + patientId +
                "\nDoctor ID: " + doctorId +
                "\nTotal Amount: ₹" + totalAmount +
                "\nBilling Date: " + billingDate + "\n";
    }
}
