package com.orvigas.kiss.construction.violation;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class UserProfileBuilderTest {

    @Test
    void buildsAProfileWhenAllFieldsAreSet() {
        UserProfile profile = new UserProfileBuilder()
                .name("Ada Lovelace")
                .email("ada@example.com")
                .age(28)
                .country("United Kingdom")
                .build();

        assertThat(profile.getName()).isEqualTo("Ada Lovelace");
        assertThat(profile.getEmail()).isEqualTo("ada@example.com");
        assertThat(profile.getAge()).isEqualTo(28);
        assertThat(profile.getCountry()).isEqualTo("United Kingdom");
    }

    @Test
    void rejectsMissingName() {
        UserProfileBuilder builder = new UserProfileBuilder()
                .email("ada@example.com")
                .age(28)
                .country("United Kingdom");

        assertThatThrownBy(builder::build)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("name is required");
    }

    @Test
    void rejectsNonPositiveAge() {
        UserProfileBuilder builder = new UserProfileBuilder()
                .name("Ada Lovelace")
                .email("ada@example.com")
                .age(0)
                .country("United Kingdom");

        assertThatThrownBy(builder::build)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("age must be positive");
    }
}
