package com.orvigas.kiss.construction.violation;

/**
 * A user's profile: name, email, age, and country of residence. Instances are only
 * reachable through {@link UserProfileBuilder}.
 *
 * @author orvigas@gmail.com
 */
public final class UserProfile {

    private final String name;
    private final String email;
    private final int age;
    private final String country;

    UserProfile(String name, String email, int age, String country) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getCountry() {
        return country;
    }
}
