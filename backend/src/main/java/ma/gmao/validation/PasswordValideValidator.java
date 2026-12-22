package ma.gmao.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.nio.charset.StandardCharsets;

public class PasswordValideValidator
        implements ConstraintValidator<PasswordValide, String> {

    private static final int MIN_LENGTH = 8;
    private static final int MAX_BYTES = 72;

    @Override
    public boolean isValid(
            String value,
            ConstraintValidatorContext context
    ) {

        if (value == null || value.isBlank()) {
            // La contrainte @NotBlank gère ce cas.
            return true;
        }

        int nombreCaracteres =
                value.codePointCount(0, value.length());

        int nombreOctets =
                value.getBytes(StandardCharsets.UTF_8).length;

        return nombreCaracteres >= MIN_LENGTH
                && nombreOctets <= MAX_BYTES;
    }
}