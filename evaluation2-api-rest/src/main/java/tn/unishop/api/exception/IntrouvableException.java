package tn.unishop.api.exception;

// Produit inexistant (404)
public class IntrouvableException extends RuntimeException {
    public IntrouvableException(String message) { super(message); }
}
