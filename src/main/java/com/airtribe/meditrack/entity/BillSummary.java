package com.airtribe.meditrack.entity;

/**
 * BillSummary - Immutable class (thread-safe)
 * Demonstrates immutability with final fields and no setters
 */
public final class BillSummary {
    
    // All fields are final - cannot be modified after construction
    private final String billId;
    private final String patientName;
    private final String doctorName;
    private final double baseAmount;
    private final double taxAmount;
    private final double totalAmount;
    private final boolean paid;
    private final long timestamp;
    
    /**
     * Constructor - only way to set values
     * @param billId Bill identifier
     * @param patientName Patient name
     * @param doctorName Doctor name
     * @param baseAmount Base consultation fee
     * @param taxAmount Tax amount
     * @param totalAmount Total amount
     * @param paid Payment status
     */
    public BillSummary(String billId, String patientName, String doctorName,
                       double baseAmount, double taxAmount, double totalAmount, boolean paid) {
        // Final fields must be initialized in constructor
        this.billId = billId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.baseAmount = baseAmount;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
        this.paid = paid;
        this.timestamp = System.currentTimeMillis();
    }
    
    // Only getters - no setters (immutable)
    public String getBillId() {
        return billId;
    }
    
    public String getPatientName() {
        return patientName;
    }
    
    public String getDoctorName() {
        return doctorName;
    }
    
    public double getBaseAmount() {
        return baseAmount;
    }
    
    public double getTaxAmount() {
        return taxAmount;
    }
    
    public double getTotalAmount() {
        return totalAmount;
    }
    
    public boolean isPaid() {
        return paid;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    /**
     * Display bill summary
     */
    public void display() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         BILL SUMMARY                  ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("  Bill ID      : " + billId);
        System.out.println("  Patient      : " + patientName);
        System.out.println("  Doctor       : Dr. " + doctorName);
        System.out.println("  ─────────────────────────────────────");
        System.out.println("  Base Amount  : ₹" + String.format("%.2f", baseAmount));
        System.out.println("  Tax Amount   : ₹" + String.format("%.2f", taxAmount));
        System.out.println("  ─────────────────────────────────────");
        System.out.println("  TOTAL        : ₹" + String.format("%.2f", totalAmount));
        System.out.println("  Status       : " + (paid ? "PAID" : "UNPAID"));
        System.out.println("╚════════════════════════════════════════╝\n");
    }
    
    @Override
    public String toString() {
        return "BillSummary{" +
                "billId='" + billId + '\'' +
                ", patient='" + patientName + '\'' +
                ", doctor='" + doctorName + '\'' +
                ", total=" + totalAmount +
                ", paid=" + paid +
                '}';
    }
    
    /**
     * Create a defensive copy (returns new instance with same values)
     * Since all fields are immutable types or primitives, this is safe
     */
    public BillSummary copy() {
        return new BillSummary(billId, patientName, doctorName, 
                              baseAmount, taxAmount, totalAmount, paid);
    }
}
