package part2;

import utils.TransactionType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Secure BankAccount class demonstrating encapsulation principles
 * for protecting sensitive banking information
 */
public class BankAccount {
    // Private fields - core principle of encapsulation
    private final String accountNumber;        // Immutable account identifier
    private final String accountHolderName;    // Immutable account holder name
    private BigDecimal balance;                // Mutable balance using BigDecimal for precision
    private final LocalDateTime creationDate; // Immutable creation timestamp
    private boolean accountActive;             // Account status
    private final List<Transaction> transactionHistory; // Private transaction log
    
    // Constants for validation
    private static final BigDecimal MIN_BALANCE = BigDecimal.ZERO;
    private static final BigDecimal MAX_TRANSACTION_AMOUNT = new BigDecimal("50000.00");
    private static final int ACCOUNT_NUMBER_LENGTH = 10;
    
    /**
     * Constructor - validates input and initializes secure state
     */
    public BankAccount(String accountHolderName, BigDecimal initialDeposit) {
        // Input validation
        if (accountHolderName == null || accountHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name cannot be null or empty");
        }
        if (initialDeposit == null || initialDeposit.compareTo(MIN_BALANCE) < 0) {
            throw new IllegalArgumentException("Initial deposit must be non-negative");
        }
        
        // Initialize immutable fields
        this.accountNumber = generateSecureAccountNumber();
        this.accountHolderName = accountHolderName.trim();
        this.creationDate = LocalDateTime.now();
        
        // Initialize mutable fields
        this.balance = initialDeposit.setScale(2, RoundingMode.HALF_UP);
        this.accountActive = true;
        this.transactionHistory = new ArrayList<>();
        
        // Log initial deposit
        if (initialDeposit.compareTo(BigDecimal.ZERO) > 0) {
            logTransaction(TransactionType.DEPOSIT, initialDeposit, "Initial deposit");
        }
    }
    
    /**
     * Secure deposit method with validation
     */
    public boolean deposit(BigDecimal amount, String description) {
        // Validate inputs
        if (!validateTransaction(amount)) {
            return false;
        }
        
        try {
            // Perform deposit
            BigDecimal newBalance = balance.add(amount);
            balance = newBalance.setScale(2, RoundingMode.HALF_UP);
            
            // Log successful transaction
            logTransaction(TransactionType.DEPOSIT, amount, description);
            
            System.out.println("Deposit successful: $" + amount);
            return true;
            
        } catch (Exception e) {
            System.err.println("Deposit failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Secure withdrawal method with validation and fraud protection
     */
    public boolean withdraw(BigDecimal amount, String description) {
        // Validate inputs
        if (!validateTransaction(amount)) {
            return false;
        }
        
        // Check for sufficient funds
        if (balance.compareTo(amount) < 0) {
            System.err.println("Withdrawal failed: Insufficient funds");
            logTransaction(TransactionType.FAILED_WITHDRAWAL, amount, "Insufficient funds: " + description);
            return false;
        }
        
        try {
            // Perform withdrawal
            BigDecimal newBalance = balance.subtract(amount);
            balance = newBalance.setScale(2, RoundingMode.HALF_UP);
            
            // Log successful transaction
            logTransaction(TransactionType.WITHDRAWAL, amount, description);
            
            System.out.println("Withdrawal successful: $" + amount);
            return true;
            
        } catch (Exception e) {
            System.err.println("Withdrawal failed: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Secure balance inquiry - returns copy, not reference
     */
    public BigDecimal getBalance() {
        if (!accountActive) {
            throw new IllegalStateException("Account is inactive");
        }
        // Return a new BigDecimal to prevent external modification
        return new BigDecimal(balance.toString());
    }
    
    /**
     * Get masked account number for display (security measure)
     */
    public String getMaskedAccountNumber() {
        if (accountNumber.length() >= 4) {
            return "****" + accountNumber.substring(accountNumber.length() - 4);
        }
        return "****";
    }
    
    /**
     * Get account holder name (read-only access)
     */
    public String getAccountHolderName() {
        return accountHolderName; // String is immutable, safe to return
    }
    
    /**
     * Get creation date (read-only access)
     */
    public LocalDateTime getCreationDate() {
        return creationDate; // LocalDateTime is immutable, safe to return
    }
    
    /**
     * Check if account is active
     */
    public boolean isActive() {
        return accountActive;
    }
    
    /**
     * Get transaction history (defensive copy for security)
     */
    public List<Transaction> getTransactionHistory() {
        // Return unmodifiable view to prevent external manipulation
        return Collections.unmodifiableList(new ArrayList<>(transactionHistory));
    }
    
    /**
     * Admin method to deactivate account (with proper authorization checks in real system)
     */
    protected void deactivateAccount(String reason) {
        this.accountActive = false;
        logTransaction(TransactionType.ACCOUNT_DEACTIVATED, BigDecimal.ZERO, reason);
    }
    
    // PRIVATE HELPER METHODS - Internal implementation details
    
    /**
     * Generate cryptographically secure account number
     */
    private String generateSecureAccountNumber() {
        // In production, this would use a more sophisticated algorithm
        String uuid = UUID.randomUUID().toString().replaceAll("-", "");
        return uuid.substring(0, ACCOUNT_NUMBER_LENGTH);
    }
    
    /**
     * Validate transaction parameters
     */
    private boolean validateTransaction(BigDecimal amount) {
        if (!accountActive) {
            System.err.println("Transaction failed: Account is inactive");
            return false;
        }
        
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.err.println("Transaction failed: Invalid amount");
            return false;
        }
        
        if (amount.compareTo(MAX_TRANSACTION_AMOUNT) > 0) {
            System.err.println("Transaction failed: Amount exceeds maximum limit");
            return false;
        }
        
        return true;
    }
    
    /**
     * Log transaction for audit trail
     */
    private void logTransaction(TransactionType type, BigDecimal amount, String description) {
        Transaction transaction = new Transaction(type, amount, balance, description);
        transactionHistory.add(transaction);
    }
    
    // Package-private method for testing (controlled access)
    String getFullAccountNumber() {
        return accountNumber;
    }
    
    @Override
    public String toString() {
        return String.format("BankAccount{accountNumber='%s', holder='%s', balance=$%.2f, active=%s}",
                getMaskedAccountNumber(), accountHolderName, balance, accountActive);
    }
}
