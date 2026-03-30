package com.example.ifu.ui.registration

data class RegistrationUiState(
    val nama: String = "",
    val email: String = "",
    val kataSandi: String = "",
    val konfirmasiKataSandi: String = "",
    val jenisKelamin: String? = null,
    val hobiTerpilih: Set<String> = emptySet(),
    val programStudiTerpilih: String? = null,
    val errorNama: String? = null,
    val errorEmail: String? = null,
    val errorKataSandi: String? = null,
    val errorKonfirmasiKataSandi: String? = null,
    val tampilkanRingkasan: Boolean = false
) {
    val fieldTerpilihValid: Boolean =
        errorNama == null &&
            errorEmail == null &&
            errorKataSandi == null &&
            errorKonfirmasiKataSandi == null &&
            nama.isNotBlank() &&
            email.isNotBlank() &&
            kataSandi.isNotBlank() &&
            konfirmasiKataSandi.isNotBlank()

    val bisaDikirim: Boolean =
        fieldTerpilihValid &&
            !jenisKelamin.isNullOrBlank() &&
            hobiTerpilih.isNotEmpty()
}

