package com.orvigas.kiss.validation.violation;

import java.util.List;

/**
 * Rejects passwords shorter than the minimum length.
 *
 * @author orvigas@gmail.com
 */
public class LengthRuleHandler extends PasswordRuleHandler {

    private static final int MINIMUM_LENGTH = 8;

    @Override
    protected void check(String password, List<String> errors) {
        if (password.length() < MINIMUM_LENGTH) {
            errors.add("Password must be at least " + MINIMUM_LENGTH + " characters long");
        }
    }
}
