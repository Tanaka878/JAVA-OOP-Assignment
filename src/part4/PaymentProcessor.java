package part4;

/**
 * Payment Processor - demonstrates runtime polymorphism
 */
class PaymentProcessor {
    
    /**
     * Process payment using any payment method (Runtime Polymorphism)
     * The actual implementation is determined at runtime based on the object type
     */
    public static boolean processPayment(Payment paymentMethod, double amount) {
        System.out.printf("Processing payment of $%.2f...%n", amount);
        
        // This is where runtime polymorphism occurs!
        // The actual process() method called depends on the runtime type of paymentMethod
        return paymentMethod.process(amount);
    }
    
    /**
     * Process multiple payments in batch
     */
    public static void processBatchPayments(Payment[] paymentMethods, double[] amounts) {
        System.out.println("=== BATCH PAYMENT PROCESSING ===");
        
        for (int i = 0; i < paymentMethods.length && i < amounts.length; i++) {
            System.out.printf("--- Payment %d ----%n", i + 1);
            boolean success = processPayment(paymentMethods[i], amounts[i]);
            
            if (!success) {
                System.out.println("⚠️ Payment failed, please try again");
            }
        }
    }
}