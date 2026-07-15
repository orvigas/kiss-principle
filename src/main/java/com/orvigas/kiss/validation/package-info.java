/**
 * Password validation scenario for the KISS principle demonstration.
 *
 * <p>The rule set is small and fixed: minimum length, at least one digit, at least one
 * uppercase letter. The {@code violation} package solves this with a Chain-of-Responsibility
 * — a pattern meant for open-ended, runtime-configurable pipelines — while the
 * {@code solution} package solves it with one class and three checks.
 */
package com.orvigas.kiss.validation;
