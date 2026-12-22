package ma.gmao.exception;

import jakarta.persistence.OptimisticLockException;
import lombok.Getter;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Structure commune des réponses d'erreur
    @Getter
    public static class ApiError {

        private final int status;
        private final String message;
        private final LocalDateTime timestamp;
        private final Map<String, String> errors;

        public ApiError(int status, String message) {

            this.status = status;
            this.message = message;
            this.timestamp = LocalDateTime.now(ZoneOffset.UTC);
            this.errors = null;
        }

        public ApiError(
                int status,
                String message,
                Map<String, String> errors
        ) {

            this.status = status;
            this.message = message;
            this.timestamp = LocalDateTime.now(ZoneOffset.UTC);
            this.errors = errors;
        }
    }

    // 404 - Ressource introuvable
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(
            ResourceNotFoundException ex
    ) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(
                        404,
                        ex.getMessage()
                ));
    }

    // 409 - Adresse e-mail déjà utilisée
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ApiError> handleEmailExists(
            EmailAlreadyExistsException ex
    ) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(
                        409,
                        ex.getMessage()
                ));
    }

    // 409 - Conflit de version détecté par le service
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ApiError> handleConflict(
            ConflictException ex
    ) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(
                        409,
                        ex.getMessage()
                ));
    }

    // 409 - Verrouillage optimiste Spring Data JPA / Hibernate
    @ExceptionHandler({
            OptimisticLockingFailureException.class,
            OptimisticLockException.class
    })
    public ResponseEntity<ApiError> handleOptimisticLock(
            Exception ex
    ) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(
                        409,
                        "Cette ressource a été modifiée par un autre "
                                + "utilisateur. Rechargez les données "
                                + "et réessayez."
                ));
    }

    // 409 - Violation d'une contrainte d'intégrité en base
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataIntegrity(
            DataIntegrityViolationException ex
    ) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(
                        409,
                        "Une contrainte d'intégrité a été violée. "
                                + "Vérifiez les données saisies."
                ));
    }

    // 400 - Erreurs de validation Jakarta
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(
            MethodArgumentNotValidException ex
    ) {

        Map<String, String> fieldErrors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        fieldError -> fieldError.getDefaultMessage() != null
                                ? fieldError.getDefaultMessage()
                                : "Valeur invalide",
                        (premier, second) -> premier,
                        LinkedHashMap::new
                ));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiError(
                        400,
                        "Données invalides.",
                        fieldErrors
                ));
    }

    // 400 - JSON mal formé ou valeur d'énumération invalide
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiError> handleUnreadable(
            HttpMessageNotReadableException ex
    ) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiError(
                        400,
                        "Corps de requête invalide. Vérifiez le format "
                                + "JSON et les valeurs des champs."
                ));
    }

    // 400 - Type de paramètre incorrect
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiError> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex
    ) {

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiError(
                        400,
                        "Le paramètre '" + ex.getName()
                                + "' possède un format invalide."
                ));
    }

    // 405 - Méthode HTTP non autorisée
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiError> handleMethodNotAllowed(
            HttpRequestMethodNotSupportedException ex
    ) {

        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
                .body(new ApiError(
                        405,
                        "Méthode HTTP non autorisée."
                ));
    }

    // 500 - Erreur interne
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(
            Exception ex
    ) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError(
                        500,
                        "Une erreur interne est survenue."
                ));
    }
}