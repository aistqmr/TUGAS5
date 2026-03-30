package com.example.ifu

import com.example.ifu.ui.registration.RegistrationViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RegistrationViewModelTest {

    @Test
    fun submitForm_opensDialog_whenFormValidAndRequirementsMet() {
        val viewModel = RegistrationViewModel()

        viewModel.onNameChange("Nabila Putri")
        viewModel.onEmailChange("nabila@kampus.ac.id")
        viewModel.onPasswordChange("password123")
        viewModel.onConfirmPasswordChange("password123")
        viewModel.onGenderSelected("Perempuan")
        viewModel.onHobbyChecked("Membaca", true)
        viewModel.onProgramStudySelected("Bisnis Digital")

        viewModel.submitForm()

        assertTrue(viewModel.uiState.canSubmit)
        assertTrue(viewModel.uiState.showSummaryDialog)
    }

    @Test
    fun submitForm_doesNotOpenDialog_whenGenderAndHobbyMissing() {
        val viewModel = RegistrationViewModel()

        viewModel.onNameChange("Rizky")
        viewModel.onEmailChange("rizky@mail.com")
        viewModel.onPasswordChange("password123")
        viewModel.onConfirmPasswordChange("password123")

        viewModel.submitForm()

        assertFalse(viewModel.uiState.canSubmit)
        assertFalse(viewModel.uiState.showSummaryDialog)
    }

    @Test
    fun resetForm_clearsAllValues() {
        val viewModel = RegistrationViewModel()

        viewModel.onNameChange("Dinda")
        viewModel.onEmailChange("dinda@mail.com")
        viewModel.onPasswordChange("password123")
        viewModel.onConfirmPasswordChange("password123")
        viewModel.onGenderSelected("Perempuan")
        viewModel.onHobbyChecked("Dengerin Musik", true)
        viewModel.onProgramStudySelected("Teknik Informatika")
        viewModel.submitForm()

        viewModel.resetForm()

        assertEquals("", viewModel.uiState.name)
        assertEquals("", viewModel.uiState.email)
        assertTrue(viewModel.uiState.selectedHobbies.isEmpty())
        assertNull(viewModel.uiState.gender)
        assertNull(viewModel.uiState.selectedProgramStudy)
        assertFalse(viewModel.uiState.showSummaryDialog)
    }
}
