package com.orvigas.kiss.validation.violation;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class PasswordValidatorTest {

    private final PasswordValidator validator = new PasswordValidator();

    @Test
    void acceptsPasswordThatSatisfiesAllRules() {
        assertThat(validator.validate("Str0ngPass")).isEmpty();
    }

    @Test
    void reportsAllViolationsForAWeakPassword() {
        assertThat(validator.validate("weak")).containsExactlyInAnyOrder(
                "Password must be at least 8 characters long",
                "Password must contain at least one digit",
                "Password must contain at least one uppercase letter");
    }

    @Test
    void reportsOnlyTheMissingUppercaseRule() {
        assertThat(validator.validate("longenough1")).containsExactly(
                "Password must contain at least one uppercase letter");
    }
}
