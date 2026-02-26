package com.esieeit.projetsi.domain.model;

import org.junit.jupiter.api.Test;
import com.esieeit.projetsi.domain.exception.ValidationException;

import static org.junit.jupiter.api.Assertions.assertThrows;

class UserValidationTest {

    @Test
    void shouldFail_whenEmailIsInvalid() {
        assertThrows(ValidationException.class,
                () -> new User("invalid-email", "alice", "hashpwd123"));
    }

    @Test
    void shouldFail_whenPseudoIsTooShort() {
        ValidationException exception = assertThrows(ValidationException.class,
                () -> new User("alice@example.com", "a", "hashpwd123"));
    }
}