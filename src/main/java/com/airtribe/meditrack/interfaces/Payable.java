package com.airtribe.meditrack.interfaces;

/**
 * Interface for entities that can be paid
 */
public interface Payable {
    
    /**
     * Calculate the total amount to be paid
     * @return The total amount
     */
    double calculateTotalAmount();
    
    /**
     * Process payment
     * @param amount The amount to pay
     * @return true if payment is successful
     */
    boolean processPayment(double amount);
    
    /**
     * Get payment status
     * @return true if paid, false otherwise
     */
    default boolean isPaid() {
        return false;
    }
    
    /**
     * Get payment details
     * @return A string representation of payment details
     */
    default String getPaymentDetails() {
        return "Payment Details: Amount = " + calculateTotalAmount();
    }
}
