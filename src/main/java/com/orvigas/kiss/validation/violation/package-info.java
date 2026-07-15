/**
 * Chain-of-Responsibility password validation — complexity that isn't earning its keep.
 *
 * <p>Three fixed rules (length, digit, uppercase) are each modeled as their own handler
 * class, wired into a linked chain at construction time. See
 * {@link com.orvigas.kiss.validation.solution} for the same behavior in one class.
 */
package com.orvigas.kiss.validation.violation;
