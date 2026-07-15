package com.orvigas.kiss.construction.violation;

/**
 * Fluent builder for {@link UserProfile}.
 *
 * <p>The generic {@link AbstractBuilder} machinery this class extends pays for itself
 * on objects with many optional fields, subclassed variants, or a construction process
 * that spans several steps. {@code UserProfile} has four required fields and one shape —
 * see {@link com.orvigas.kiss.construction.solution.UserProfile} for the same object and
 * the same validation, built directly as a record.
 *
 * @author orvigas@gmail.com
 */
public class UserProfileBuilder extends AbstractBuilder<UserProfile, UserProfileBuilder> {

    private String name;
    private String email;
    private int age;
    private String country;

    public UserProfileBuilder name(String name) {
        this.name = name;
        return self();
    }

    public UserProfileBuilder email(String email) {
        this.email = email;
        return self();
    }

    public UserProfileBuilder age(int age) {
        this.age = age;
        return self();
    }

    public UserProfileBuilder country(String country) {
        this.country = country;
        return self();
    }

    @Override
    protected UserProfileBuilder self() {
        return this;
    }

    @Override
    public UserProfile build() {
        if (name == null || name.isBlank()) {
            throw new IllegalStateException("name is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalStateException("email is required");
        }
        if (age <= 0) {
            throw new IllegalStateException("age must be positive");
        }
        if (country == null || country.isBlank()) {
            throw new IllegalStateException("country is required");
        }
        return new UserProfile(name, email, age, country);
    }
}
