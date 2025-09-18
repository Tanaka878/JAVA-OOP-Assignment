package part4;

/**
 * PayPal Payment implementation
 */
class PayPalPayment implements Payment {
    private String email;
    private String password;
    
    public PayPalPayment(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    @Override
    public boolean process(double amount) {
        System.out.println("=== PAYPAL PAYMENT ===");
        
        // Validation
        if (amount <= 0) {
            System.out.println("❌ Payment failed: Invalid amount");
            return false;
        }
        
        if (amount > 25000) {
            System.out.println("❌ Payment failed: Amount exceeds PayPal daily limit");
            return false;
        }
        
        // Simulate authentication
        System.out.printf("🔐 Authenticating PayPal account: %s%n", email);
        System.out.println("🔄 Connecting to PayPal servers...");
        
        // Simulate processing
        System.out.printf("💰 Processing PayPal payment of $%.2f%n", amount);
        
        // Simulate network delay
        try {
            Thread.sleep(800); // 0.8 seconds processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("✅ PayPal payment successful!");
        System.out.printf("Transaction ID: PP-%d%n", System.currentTimeMillis());
        System.out.println("📧 Confirmation email sent to: " + email);
        System.out.println();
        
        return true;
    }
    
    public String getEmail() {
        return email;
    }
}
