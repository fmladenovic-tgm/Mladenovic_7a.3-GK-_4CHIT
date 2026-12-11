package at.ac.tgm.handler;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Fängt Exceptions aller Controller global ab und wandelt sie in eine Antwort mit passendem
 * Statuscode um, damit kein 500 Internal Server Error mit Stacktrace an den Client geschickt wird.
 */
@ControllerAdvice
@ResponseBody
public class GlobalExceptionHandler {
    private HttpHeaders headers = new org.springframework.http.HttpHeaders();
    
    public GlobalExceptionHandler() {
        // Wäre sonst wegen @ResponseBody standardmäßig APPLICATION_JSON
        headers.setContentType(MediaType.TEXT_PLAIN);
    }
    
    /**
     * Validierungsfehler der Jakarta-Annotationen (z.B. @NotBlank, @Size)
     *
     * @param e Exception mit allen fehlgeschlagenen Validierungen
     * @return 400 Bad Request mit einer Zeile pro Fehler (Feldname + Meldung)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handle(MethodArgumentNotValidException e) {
        List<String> list = new ArrayList<>();
        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            list.add(error.getField() + " " + error.getDefaultMessage());
        }
        String body = String.join("\n", list);
        return new ResponseEntity<>(body, headers, HttpStatus.BAD_REQUEST);
    }
    
    /**
     * Ressource nicht gefunden (z.B. Artikel mit unbekannter id)
     *
     * @param e Exception mit Fehlermeldung
     * @return 404 Not Found mit der Fehlermeldung
     */
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handler(NoSuchElementException e) {
        String body = e.getMessage();
        return new ResponseEntity<>(body, headers, HttpStatus.NOT_FOUND);
    }

    /**
     * Ungültige Eingabe, die nicht per Annotation geprüft werden kann (z.B. id bei POST nicht null)
     *
     * @param e Exception mit Fehlermeldung
     * @return 400 Bad Request mit der Fehlermeldung
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handler(IllegalArgumentException e) {
        String body = e.getMessage();
        return new ResponseEntity<>(body, headers, HttpStatus.BAD_REQUEST);
    }
}

