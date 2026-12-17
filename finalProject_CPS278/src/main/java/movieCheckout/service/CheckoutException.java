package movieCheckout.service;

// Thrown when a checkout or return breaks a business rule; the message is shown to the user
public class CheckoutException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public CheckoutException(String message) {
        super(message);
    }
}