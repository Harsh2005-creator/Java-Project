package com.ecommerce.rmi;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Random;
import java.util.logging.Logger;

/**
 * PaymentServiceImpl - Actual implementation of the RMI Payment Service.
 * 
 * This class extends UnicastRemoteObject which makes it a proper RMI server object.
 * It runs as a separate distributed service - that's the "Distributed Layer" in the project.
 * 
 * TO START THE RMI SERVER:
 * Run the main() method of this class BEFORE starting Tomcat.
 */
public class PaymentServiceImpl extends UnicastRemoteObject implements PaymentService {

    private static final Logger logger = Logger.getLogger(PaymentServiceImpl.class.getName());
    private static final long serialVersionUID = 1L;

    // Constructor must throw RemoteException (RMI requirement)
    public PaymentServiceImpl() throws RemoteException {
        super();
    }

    /**
     * Simulates payment processing.
     * In a real system, this would call a payment gateway (Razorpay, Stripe etc.)
     */
    @Override
    public boolean processPayment(int orderId, double amount, String method) throws RemoteException {
        logger.info("🔄 Processing payment | OrderID: " + orderId +
                    " | Amount: ₹" + amount + " | Method: " + method);

        // Simulate processing delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Simulate 95% success rate (real-world simulation)
        boolean success = new Random().nextInt(100) < 95;

        if (success) {
            logger.info("✅ Payment SUCCESS for OrderID: " + orderId);
        } else {
            logger.warning("❌ Payment FAILED for OrderID: " + orderId);
        }

        return success;
    }

    /**
     * Validates if a transaction ID is valid (non-empty and correct format)
     */
    @Override
    public boolean validatePayment(String transactionId) throws RemoteException {
        if (transactionId == null || transactionId.isEmpty()) {
            return false;
        }
        // Check if transaction ID starts with "TXN" (our format)
        boolean valid = transactionId.startsWith("TXN") && transactionId.length() > 6;
        logger.info("Validating Transaction: " + transactionId + " | Valid: " + valid);
        return valid;
    }

    /**
     * Generates a unique transaction ID
     */
    @Override
    public String generateTransactionId(int orderId) throws RemoteException {
        String txnId = "TXN" + orderId + System.currentTimeMillis();
        logger.info("Generated Transaction ID: " + txnId);
        return txnId;
    }

    /**
     * MAIN METHOD - Run this to start the RMI Payment Server
     * Run this BEFORE starting Tomcat!
     */
    public static void main(String[] args) {
        try {
            // Create the RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Create the payment service object
            PaymentServiceImpl paymentService = new PaymentServiceImpl();

            // Register it in the RMI registry with name "PaymentService"
            registry.rebind("PaymentService", paymentService);

            System.out.println("✅ RMI Payment Server started on port 1099");
            System.out.println("📡 Service registered as: PaymentService");
            System.out.println("⏳ Waiting for requests...");

        } catch (RemoteException e) {
            System.err.println("❌ Failed to start RMI Server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
