package com.orvigas.kiss.construction.solution;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class UserProfileTest {

    @Test
    void createsAProfileWhenAllFieldsAreValid() {
        UserProfile profile = new UserProfile("Ada Lovelace", "ada@example.com", 28, "United Kingdom");

        assertThat(profile.name()).isEqualTo("Ada Lovelace");
        assertThat(profile.email()).isEqualTo("ada@example.com");
        assertThat(profile.age()).isEqualTo(28);
        assertThat(profile.country()).isEqualTo("United Kingdom");
    }

    @Test
    void rejectsMissingName() {
        assertThatThrownBy(() -> new UserProfile("", "ada@example.com", 28, "United Kingdom"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("name is required");
    }

    @Test
    void rejectsNonPositiveAge() {
        assertThatThrownBy(() -> new UserProfile("Ada Lovelace", "ada@example.com", 0, "United Kingdom"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("age must be positive");
    }
}
