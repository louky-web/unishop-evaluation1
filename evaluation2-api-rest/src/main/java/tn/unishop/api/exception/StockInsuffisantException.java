package tn.unishop.api.exception;

// Pas assez de stock (409)
public class StockInsuffisantException extends RuntimeException {
    public StockInsuffisantException(String message) { super(message); }
}
