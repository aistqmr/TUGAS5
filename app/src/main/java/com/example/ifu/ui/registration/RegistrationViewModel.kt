package com.example.ifu.ui.registration

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class RegistrationViewModel : ViewModel() {
    var uiState by mutableStateOf(RegistrationUiState())
        private set

    val jenisKelaminOptions = listOf("Laki-laki", "Perempuan")
    val hobiOptions = listOf("Nonton drakor", "Membaca", "Dengerin musik", "Gaming")
    val programStudiOptions = listOf(
        "Teknik Informatika",
        "Teknik Industri",
        "Desain Komunikasi Visual",
        "Bisnis Digital",
        "Manajemen Ritel"
    )

    fun onNamaChange(value: String) {
        uiState = uiState.copy(
            nama = value,
            errorNama = RegistrationValidator.validateName(value)
        )
    }

    fun onEmailChange(value: String) {
        uiState = uiState.copy(
            email = value,
            errorEmail = RegistrationValidator.validateEmail(value)
        )
    }

    fun onKataSandiChange(value: String) {
        uiState = uiState.copy(
            kataSandi = value,
            errorKataSandi = RegistrationValidator.validatePassword(value),
            errorKonfirmasiKataSandi = RegistrationValidator.validateConfirmPassword(
                value,
                uiState.konfirmasiKataSandi
            )
        )
    }

    fun onKonfirmasiKataSandiChange(value: String) {
        uiState = uiState.copy(
            konfirmasiKataSandi = value,
            errorKonfirmasiKataSandi = RegistrationValidator.validateConfirmPassword(
                uiState.kataSandi,
                value
            )
        )
    }

    fun onJenisKelaminSelected(value: String) {
        uiState = uiState.copy(jenisKelamin = value)
    }

    fun onProgramStudiSelected(value: String) {
        uiState = uiState.copy(programStudiTerpilih = value)
    }

    fun onHobiChecked(hobi: String, checked: Boolean) {
        val updatedHobbies = uiState.hobiTerpilih.toMutableSet().apply {
            if (checked) add(hobi) else remove(hobi)
        }
        uiState = uiState.copy(hobiTerpilih = updatedHobbies)
    }

    fun submitForm() {
        validateAllFields()
        if (uiState.bisaDikirim) {
            uiState = uiState.copy(tampilkanRingkasan = true)
        }
    }

    fun dismissDialog() {
        uiState = uiState.copy(tampilkanRingkasan = false)
    }

    fun resetForm() {
        uiState = RegistrationUiState()
    }

    private fun validateAllFields() {
        uiState = uiState.copy(
            errorNama = RegistrationValidator.validateName(uiState.nama),
            errorEmail = RegistrationValidator.validateEmail(uiState.email),
            errorKataSandi = RegistrationValidator.validatePassword(uiState.kataSandi),
            errorKonfirmasiKataSandi = RegistrationValidator.validateConfirmPassword(
                uiState.kataSandi,
                uiState.konfirmasiKataSandi
            )
        )
    }
}
