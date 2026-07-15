package com.orvigas.kiss.validation.violation;

import java.util.List;

/**
 * Rejects passwords that contain no uppercase letter.
 *
 * @author orvigas@gmail.com
 */
public class UppercaseRuleHandler extends PasswordRuleHandler {

    @Override
    protected void check(String password, List<String> errors) {
        if (password.chars().noneMatch(Character::isUpperCase)) {
            errors.add("Password must contain at least one uppercase letter");
        }
    }
}
