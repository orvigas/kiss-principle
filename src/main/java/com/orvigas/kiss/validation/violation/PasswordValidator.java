package com.orvigas.kiss.validation.violation;

import java.util.ArrayList;
import java.util.List;

/**
 * Validates passwords by assembling and running a chain of rule handlers.
 *
 * <p>Chain-of-Responsibility earns its cost when handlers are added, removed, or
 * reordered at runtime by different callers. Here the three rules are fixed and always
 * run in the same order, so this class buys the reader an abstract base class and three
 * subclasses ({@link LengthRuleHandler}, {@link DigitRuleHandler},
 * {@link UppercaseRuleHandler}) to reach the exact same result as
 * {@link com.orvigas.kiss.validation.solution.PasswordValidator}.
 *
 * @author orvigas@gmail.com
 */
public class PasswordValidator {

    private final PasswordRuleHandler chain;

    public PasswordValidator() {
        PasswordRuleHandler length = new LengthRuleHandler();
        PasswordRuleHandler digit = new DigitRuleHandler();
        PasswordRuleHandler uppercase = new UppercaseRuleHandler();
        length.setNext(digit).setNext(uppercase);
        this.chain = length;
    }

    /**
     * Validates a password against the length, digit, and uppercase rules.
     *
     * @param password password to validate
     * @return violation messages, empty when the password satisfies every rule
     */
    public List<String> validate(String password) {
        List<String> errors = new ArrayList<>();
        chain.handle(password, errors);
        return errors;
    }
}
