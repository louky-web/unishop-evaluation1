package tn.unishop.api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

// Gestion des erreurs au meme endroit pour toute l'API
@RestControllerAdvice
public class GestionErreurs {
    @ExceptionHandler(IntrouvableException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> introuvable(IntrouvableException e) {
        return Map.of("erreur", e.getMessage());
    }

    @ExceptionHandler(StockInsuffisantException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> stock(StockInsuffisantException e) {
        return Map.of("erreur", e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> invalide(MethodArgumentNotValidException e) {
        return Map.of("erreur", "Donnees invalides : " + e.getBindingResult().getFieldError().getField());
    }
}
