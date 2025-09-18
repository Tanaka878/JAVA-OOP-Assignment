package part4;

/**
 * Credit Card Payment implementation
 */
class CreditCardPayment implements Payment {
    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;
    private String cvv;
    
    public CreditCardPayment(String cardNumber, String cardHolderName, 
                           String expiryDate, String cvv) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }
    
    @Override
    public boolean process(double amount) {
        System.out.println("=== CREDIT CARD PAYMENT ===");
        
        // Validation
        if (amount <= 0) {
            System.out.println("❌ Payment failed: Invalid amount");
            return false;
        }
        
        if (amount > 10000) {
            System.out.println("❌ Payment failed: Amount exceeds credit limit");
            return false;
        }
        
        // Simulate processing
        System.out.printf("💳 Processing credit card payment of $%.2f%n", amount);
        System.out.printf("Card: ****-****-****-%s%n", 
                         cardNumber.substring(cardNumber.length() - 4));
        System.out.printf("Cardholder: %s%n", cardHolderName);
        
        // Simulate network delay
        try {
            Thread.sleep(1000); // 1 second processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("✅ Credit card payment successful!");
        System.out.printf("Transaction ID: CC-%d%n", System.currentTimeMillis());
        System.out.println();
        
        return true;
    }
    
    public String getMaskedCardNumber() {
        return "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
    }
}