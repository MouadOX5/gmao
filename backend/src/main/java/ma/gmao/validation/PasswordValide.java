package ma.gmao.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PasswordValideValidator.class)
public @interface PasswordValide {

    String message() default "Le mot de passe doit contenir au moins 8 caractères et ne pas dépasser 72 octets UTF-8";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}