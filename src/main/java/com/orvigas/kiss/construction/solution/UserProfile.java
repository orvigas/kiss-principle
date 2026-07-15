package com.orvigas.kiss.construction.solution;

/**
 * A user's profile: name, email, age, and country of residence.
 *
 * <p>Same fields and validation as
 * {@link com.orvigas.kiss.construction.violation.UserProfile}, built through
 * {@link com.orvigas.kiss.construction.violation.UserProfileBuilder}. Four required
 * fields and one shape don't need a builder hierarchy — the compact constructor
 * validates, and callers construct it directly.
 *
 * @param name full name, required
 * @param email contact email, required
 * @param age age in years, must be positive
 * @param country country of residence, required
 * @author orvigas@gmail.com
 */
public record UserProfile(String name, String email, int age, String country) {

    public UserProfile {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email is required");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("age must be positive");
        }
        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("country is required");
        }
    }
}
