package part4;

/**
 * Bitcoin Payment implementation
 */
class BitcoinPayment implements Payment {
    private String walletAddress;
    private String privateKey;
    private static final double BTC_TO_USD_RATE = 42000.0; // Simulated exchange rate
    
    public BitcoinPayment(String walletAddress, String privateKey) {
        this.walletAddress = walletAddress;
        this.privateKey = privateKey;
    }
    
    @Override
    public boolean process(double amount) {
        System.out.println("=== BITCOIN PAYMENT ===");
        
        // Validation
        if (amount <= 0) {
            System.out.println("❌ Payment failed: Invalid amount");
            return false;
        }
        
        if (amount > 100000) {
            System.out.println("❌ Payment failed: Amount exceeds maximum Bitcoin transaction limit");
            return false;
        }
        
        // Calculate Bitcoin equivalent
        double btcAmount = amount / BTC_TO_USD_RATE;
        
        // Simulate blockchain processing
        System.out.printf("₿ Processing Bitcoin payment of $%.2f (%.6f BTC)%n", amount, btcAmount);
        System.out.printf("From wallet: %s...%s%n", 
                         walletAddress.substring(0, 6), 
                         walletAddress.substring(walletAddress.length() - 6));
        System.out.println("🔗 Broadcasting transaction to blockchain...");
        System.out.println("⛏️ Waiting for network confirmation...");
        
        // Simulate longer processing time for blockchain
        try {
            Thread.sleep(2000); // 2 seconds processing time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("✅ Bitcoin payment confirmed!");
        System.out.printf("Transaction Hash: %s%n", generateTransactionHash());
        System.out.printf("Network Fee: $%.2f%n", amount * 0.001); // 0.1% fee
        System.out.println();
        
        return true;
    }
    
    private String generateTransactionHash() {
        return "0x" + Long.toHexString(System.currentTimeMillis()) + 
               Long.toHexString((long)(Math.random() * 1000000));
    }
    
    public String getMaskedWalletAddress() {
        return walletAddress.substring(0, 6) + "..." + 
               walletAddress.substring(walletAddress.length() - 6);
    }
}
