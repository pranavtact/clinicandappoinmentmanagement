package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Payable;
import com.airtribe.meditrack.constants.Constants;

/**
 * Bill class - implements Payable interface
 * Demonstrates interface implementation and polymorphism
 */
public class Bill extends MedicalEntity implements Payable {
    
    // Private fields
    private Appointment appointment;
    private double baseAmount;
    private double taxAmount;
    private double totalAmount;
    private boolean paid;
    private String paymentMethod;
    
    // Static counter
    private static int totalBills = 0;
    
    // Static block
    static {
        System.out.println("Bill class loaded");
    }
    
    /**
     * Constructor
     */
    public Bill(String id, Appointment appointment, double baseAmount) {
        super(id);
        this.appointment = appointment;
        this.baseAmount = baseAmount;
        this.taxAmount = baseAmount * Constants.TAX_RATE;
        this.totalAmount = baseAmount + taxAmount;
        this.paid = false;
        this.paymentMethod = "";
        totalBills++;
    }
    
    // Getters and Setters
    public Appointment getAppointment() {
        return appointment;
    }
    
    public void setAppointment(Appointment appointment) {
        this.appointment = appointment;
    }
    
    public double getBaseAmount() {
        return baseAmount;
    }
    
    public void setBaseAmount(double baseAmount) {
        this.baseAmount = baseAmount;
        this.taxAmount = baseAmount * Constants.TAX_RATE;
        this.totalAmount = baseAmount + taxAmount;
    }
    
    public double getTaxAmount() {
        return taxAmount;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public String getPaymentMethod() {
        return paymentMethod;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    public static int getTotalBills() {
        return totalBills;
    }
    
    @Override
    public String getEntityType() {
        return "Bill";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("=== Bill Information ===");
        System.out.println("Bill ID: " + getId());
        System.out.println("Appointment ID: " + appointment.getId());
        System.out.println("Patient: " + appointment.getPatient().getName());
        System.out.println("Doctor: Dr. " + appointment.getDoctor().getName());
        System.out.println("Base Amount: ₹" + String.format("%.2f", baseAmount));
        System.out.println("Tax (" + (Constants.TAX_RATE * 100) + "%): ₹" + String.format("%.2f", taxAmount));
        System.out.println("Total Amount: ₹" + String.format("%.2f", totalAmount));
        System.out.println("Payment Status: " + (paid ? "Paid" : "Unpaid"));
        if (paid && !paymentMethod.isEmpty()) {
            System.out.println("Payment Method: " + paymentMethod);
        }
    }
    
    /**
     * Implementation of Payable interface
     */
    @Override
    public double calculateTotalAmount() {
        return totalAmount;
    }
    
    /**
     * Implementation of Payable interface
     */
    @Override
    public boolean processPayment(double amount) {
        if (amount >= totalAmount && !paid) {
            paid = true;
            System.out.println("Payment of ₹" + amount + " processed successfully!");
            if (amount > totalAmount) {
                System.out.println("Change: ₹" + String.format("%.2f", (amount - totalAmount)));
            }
            return true;
        } else if (paid) {
            System.out.println("Bill already paid!");
            return false;
        } else {
            System.out.println("Insufficient amount. Required: ₹" + totalAmount);
            return false;
        }
    }
    
    /**
     * Override isPaid from Payable interface
     */
    @Override
    public boolean isPaid() {
        return paid;
    }
    
    /**
     * Override getPaymentDetails from Payable interface
     */
    @Override
    public String getPaymentDetails() {
        return "Bill ID: " + getId() + 
               "\nBase Amount: ₹" + String.format("%.2f", baseAmount) +
               "\nTax: ₹" + String.format("%.2f", taxAmount) +
               "\nTotal: ₹" + String.format("%.2f", totalAmount) +
               "\nStatus: " + (paid ? "Paid" : "Unpaid");
    }
    
    /**
     * Generate bill - demonstrates polymorphic behavior
     * Can be overridden in subclasses for different billing strategies
     */
    public BillSummary generateBillSummary() {
        return new BillSummary(
            getId(),
            appointment.getPatient().getName(),
            appointment.getDoctor().getName(),
            baseAmount,
            taxAmount,
            totalAmount,
            paid
        );
    }
    
    @Override
    public String toString() {
        return "Bill [ID=" + getId() + ", Total=₹" + String.format("%.2f", totalAmount) + 
               ", Paid=" + paid + "]";
    }
}
