package com.orvigas.kiss.validation.solution;

import java.util.ArrayList;
import java.util.List;

/**
 * Validates passwords against three fixed rules: minimum length, at least one digit,
 * at least one uppercase letter.
 *
 * <p>Same behavior as {@link com.orvigas.kiss.validation.violation.PasswordValidator},
 * minus the abstract handler class and three handler subclasses. A rule set this small
 * and stable doesn't need runtime-composable middleware — a method that checks each
 * rule in turn is easier to read, easier to change, and just as testable.
 *
 * @author orvigas@gmail.com
 */
public class PasswordValidator {

    private static final int MINIMUM_LENGTH = 8;

    /**
     * Validates a password against the length, digit, and uppercase rules.
     *
     * @param password password to validate
     * @return violation messages, empty when the password satisfies every rule
     */
    public List<String> validate(String password) {
        List<String> errors = new ArrayList<>();
        if (password.length() < MINIMUM_LENGTH) {
            errors.add("Password must be at least " + MINIMUM_LENGTH + " characters long");
        }
        if (password.chars().noneMatch(Character::isDigit)) {
            errors.add("Password must contain at least one digit");
        }
        if (password.chars().noneMatch(Character::isUpperCase)) {
            errors.add("Password must contain at least one uppercase letter");
        }
        return errors;
    }
}
