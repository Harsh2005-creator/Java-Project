package com.ecommerce.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * PaymentService - RMI Remote Interface.
 * 
 * In RMI (Remote Method Invocation), this interface defines
 * the methods that can be called REMOTELY from another JVM.
 * Think of it as a contract - what the payment server offers.
 */
public interface PaymentService extends Remote {

    /**
     * Process a payment remotely
     * @param orderId - the order being paid for
     * @param amount  - amount to charge
     * @param method  - "CARD", "UPI", "NETBANKING"
     * @return true if payment succeeded
     */
    boolean processPayment(int orderId, double amount, String method) throws RemoteException;

    /**
     * Validate a payment (check if it was processed)
     * @param transactionId - unique transaction reference
     * @return true if valid
     */
    boolean validatePayment(String transactionId) throws RemoteException;

    /**
     * Generate a transaction ID for an order
     * @param orderId - the order ID
     * @return a unique transaction reference string
     */
    String generateTransactionId(int orderId) throws RemoteException;
}
