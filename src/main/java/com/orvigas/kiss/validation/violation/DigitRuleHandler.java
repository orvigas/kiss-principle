package com.orvigas.kiss.validation.violation;

import java.util.List;

/**
 * Rejects passwords that contain no digit.
 *
 * @author orvigas@gmail.com
 */
public class DigitRuleHandler extends PasswordRuleHandler {

    @Override
    protected void check(String password, List<String> errors) {
        if (password.chars().noneMatch(Character::isDigit)) {
            errors.add("Password must contain at least one digit");
        }
    }
}
