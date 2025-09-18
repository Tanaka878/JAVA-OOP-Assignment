package part2;

import utils.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

class Transaction {
    private final TransactionType type;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final String description;
    private final LocalDateTime timestamp;
    
    public Transaction(TransactionType type, BigDecimal amount, BigDecimal balanceAfter, String description) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters only - immutable transaction record
    public TransactionType getType() { return type; }
    public BigDecimal getAmount() { return new BigDecimal(amount.toString()); }
    public BigDecimal getBalanceAfter() { return new BigDecimal(balanceAfter.toString()); }
    public String getDescription() { return description; }
    public LocalDateTime getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        return String.format("%s: $%.2f - %s (Balance: $%.2f) [%s]",
                type, amount, description, balanceAfter, timestamp);
    }
}