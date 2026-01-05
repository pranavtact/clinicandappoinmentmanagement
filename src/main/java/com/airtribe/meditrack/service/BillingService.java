package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

/**
 * BillingService - Service for billing operations
 * Demonstrates Factory Pattern for bill creation
 */
public class BillingService {
    
    private final DataStore<Bill> billStore;
    private final IdGenerator idGenerator;
    
    /**
     * Constructor
     */
    public BillingService() {
        this.billStore = new DataStore<>("Bill");
        this.idGenerator = IdGenerator.getInstance();
    }
    
    /**
     * Create a standard bill - Factory Method Pattern
     */
    public Bill createBill(Appointment appointment) throws InvalidDataException {
        if (appointment == null) {
            throw new InvalidDataException("Appointment cannot be null");
        }
        
        if (appointment.getStatus() != AppointmentStatus.COMPLETED) {
            throw new InvalidDataException("Can only bill completed appointments");
        }
        
        String billId = idGenerator.generateBillId();
        double baseAmount = appointment.getDoctor().getConsultationFee();
        
        Bill bill = new Bill(billId, appointment, baseAmount);
        billStore.put(billId, bill);
        
        System.out.println("✓ Bill created: " + billId);
        return bill;
    }
    
    /**
     * Create bill with custom amount - Factory overload
     */
    public Bill createBill(Appointment appointment, double customAmount) 
            throws InvalidDataException {
        if (appointment == null) {
            throw new InvalidDataException("Appointment cannot be null");
        }
        
        String billId = idGenerator.generateBillId();
        Bill bill = new Bill(billId, appointment, customAmount);
        billStore.put(billId, bill);
        
        System.out.println("✓ Bill created with custom amount: " + billId);
        return bill;
    }
    
    /**
     * Get bill by ID
     */
    public Bill getBill(String billId) {
        return billStore.get(billId);
    }
    
    /**
     * Process payment for a bill
     */
    public boolean processPayment(String billId, double amount, String paymentMethod) 
            throws InvalidDataException {
        Bill bill = billStore.get(billId);
        if (bill == null) {
            throw new InvalidDataException("Bill not found: " + billId);
        }
        
        bill.setPaymentMethod(paymentMethod);
        boolean success = bill.processPayment(amount);
        
        if (success) {
            System.out.println("✓ Payment processed for bill: " + billId);
        }
        
        return success;
    }
    
    /**
     * Generate bill summary
     */
    public BillSummary generateBillSummary(String billId) throws InvalidDataException {
        Bill bill = billStore.get(billId);
        if (bill == null) {
            throw new InvalidDataException("Bill not found: " + billId);
        }
        
        return bill.generateBillSummary();
    }
    
    /**
     * Get all bills
     */
    public java.util.List<Bill> getAllBills() {
        return billStore.getAll();
    }
    
    /**
     * Get unpaid bills
     */
    public java.util.List<Bill> getUnpaidBills() {
        return billStore.getAll().stream()
                .filter(b -> !b.isPaid())
                .collect(java.util.stream.Collectors.toList());
    }
    
    /**
     * Get paid bills
     */
    public java.util.List<Bill> getPaidBills() {
        return billStore.getAll().stream()
                .filter(Bill::isPaid)
                .collect(java.util.stream.Collectors.toList());
    }
    
    /**
     * Calculate total revenue - using streams
     */
    public double calculateTotalRevenue() {
        return billStore.getAll().stream()
                .filter(Bill::isPaid)
                .mapToDouble(Bill::getTotalAmount)
                .sum();
    }
    
    /**
     * Calculate pending revenue
     */
    public double calculatePendingRevenue() {
        return billStore.getAll().stream()
                .filter(b -> !b.isPaid())
                .mapToDouble(Bill::getTotalAmount)
                .sum();
    }
    
    /**
     * Display all bills
     */
    public void displayAllBills() {
        java.util.List<Bill> bills = billStore.getAll();
        if (bills.isEmpty()) {
            System.out.println("No bills found.");
            return;
        }
        
        System.out.println("\n All Bills");
        for (Bill bill : bills) {
            System.out.println(bill);
        }
    }
    
    /**
     * Get bill count
     */
    public int getBillCount() {
        return billStore.size();
    }
}
