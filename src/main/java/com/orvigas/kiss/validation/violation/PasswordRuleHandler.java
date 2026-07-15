package com.orvigas.kiss.validation.violation;

import java.util.List;

/**
 * Base handler in a Chain-of-Responsibility over password rules. Each concrete handler
 * checks one rule and forwards the password to the next handler in the chain.
 *
 * @author orvigas@gmail.com
 */
public abstract class PasswordRuleHandler {

    private PasswordRuleHandler next;

    /**
     * Appends the next handler in the chain.
     *
     * @param next handler to run after this one
     * @return the handler passed in, so calls can be chained fluently
     */
    public PasswordRuleHandler setNext(PasswordRuleHandler next) {
        this.next = next;
        return next;
    }

    /**
     * Runs this handler's check and forwards to the rest of the chain.
     *
     * @param password password under validation
     * @param errors mutable list that accumulates violation messages
     */
    public void handle(String password, List<String> errors) {
        check(password, errors);
        if (next != null) {
            next.handle(password, errors);
        }
    }

    /**
     * Evaluates this handler's single rule against the password.
     *
     * @param password password under validation
     * @param errors mutable list that accumulates violation messages
     */
    protected abstract void check(String password, List<String> errors);
}
