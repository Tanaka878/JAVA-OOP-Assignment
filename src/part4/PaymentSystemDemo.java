package part4;

/**
 * Test program demonstrating runtime polymorphism
 */
public class PaymentSystemDemo {
    public static void main(String[] args) {
        System.out.println("=== PAYMENT SYSTEM WITH RUNTIME POLYMORPHISM ===\n");
        
        // Create different payment method objects
        Payment creditCard = new CreditCardPayment("1234567812345678", "John Doe", "12/25", "123");
        Payment paypal = new PayPalPayment("john.doe@email.com", "securePassword123");
        Payment bitcoin = new BitcoinPayment("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "privateKey123");
        
        // Test individual payments using runtime polymorphism
        System.out.println("1. INDIVIDUAL PAYMENT TESTS:");
        System.out.println("Each Payment reference calls different implementations at runtime!\n");
        
        // Same method call, different implementations executed
        PaymentProcessor.processPayment(creditCard, 299.99);
        PaymentProcessor.processPayment(paypal, 1549.50);
        PaymentProcessor.processPayment(bitcoin, 5000.00);
        
        // Test polymorphic array
        System.out.println("2. POLYMORPHIC ARRAY DEMONSTRATION:");
        Payment[] paymentMethods = {creditCard, paypal, bitcoin};
        double[] amounts = {150.00, 750.25, 2000.00};
        
        PaymentProcessor.processBatchPayments(paymentMethods, amounts);
        
        // Test error handling
        System.out.println("3. ERROR HANDLING TESTS:");
        System.out.println("Testing invalid amounts and limits...\n");
        
        PaymentProcessor.processPayment(creditCard, -50.00);    // Invalid amount
        PaymentProcessor.processPayment(creditCard, 15000.00);  // Exceeds credit limit
        PaymentProcessor.processPayment(paypal, 30000.00);      // Exceeds PayPal limit
        PaymentProcessor.processPayment(bitcoin, 150000.00);    // Exceeds Bitcoin limit
        
        // Demonstrate runtime type determination
        System.out.println("4. RUNTIME TYPE DEMONSTRATION:");
        demonstrateRuntimePolymorphism();
        
        System.out.println("=== POLYMORPHISM PRINCIPLES DEMONSTRATED ===");
        System.out.println("✓ INTERFACE: Payment defines contract for all payment methods");
        System.out.println("✓ IMPLEMENTATION: Each class provides unique process() implementation");
        System.out.println("✓ RUNTIME POLYMORPHISM: Method resolution happens at runtime");
        System.out.println("✓ CODE FLEXIBILITY: New payment methods can be added without changing existing code");
        System.out.println("✓ UNIFORM INTERFACE: All payments processed through same method call");
    }
    
    /**
     * Demonstrates how the same reference can behave differently at runtime
     */
    private static void demonstrateRuntimePolymorphism() {
        System.out.println("Creating Payment reference that changes behavior at runtime:");
        
        Payment dynamicPayment; // Single reference variable
        
        // Same reference, different objects at runtime
        dynamicPayment = new CreditCardPayment("9876543210987654", "Alice Smith", "06/26", "456");
        System.out.println("Payment reference now points to CreditCard:");
        dynamicPayment.process(100.00);
        
        dynamicPayment = new PayPalPayment("alice.smith@email.com", "password456");
        System.out.println("Same Payment reference now points to PayPal:");
        dynamicPayment.process(200.00);
        
        dynamicPayment = new BitcoinPayment("3J98t1WpEZ73CNmQviecrnyiWrnqRhWNLy", "privateKey456");
        System.out.println("Same Payment reference now points to Bitcoin:");
        dynamicPayment.process(300.00);
        
        System.out.println("🎯 Runtime Polymorphism: Same variable, different behaviors!");
        System.out.println();
    }
}