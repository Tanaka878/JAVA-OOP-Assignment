package part4;

/**
 * Payment interface defining the contract for all payment methods
 */
public interface Payment {
    /**
     * Process payment for the given amount
     * @param amount The amount to be processed
     * @return boolean indicating success or failure
     */
    boolean process(double amount);
}
