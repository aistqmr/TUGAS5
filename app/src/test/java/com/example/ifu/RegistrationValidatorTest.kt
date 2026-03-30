package com.example.ifu

import com.example.ifu.ui.registration.RegistrationValidator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RegistrationValidatorTest {

    @Test
    fun validateEmail_returnsError_whenFormatInvalid() {
        val result = RegistrationValidator.validateEmail("ifu-at-email")

        assertEquals("Format email tidak valid.", result)
    }

    @Test
    fun validateConfirmPassword_returnsError_whenPasswordsDoNotMatch() {
        val result = RegistrationValidator.validateConfirmPassword(
            password = "password123",
            confirmPassword = "password321"
        )

        assertEquals("Confirm Password harus sama dengan Password.", result)
    }

    @Test
    fun validateName_returnsNull_whenFilled() {
        val result = RegistrationValidator.validateName("Alya Ramadhani")

        assertNull(result)
    }
}

