package com.example.ifu.ui.registration

object RegistrationValidator {
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun validateName(value: String): String? {
        return if (value.isBlank()) {
            "Nama ga boleh kosong, isi dong 😊"
        } else {
            null
        }
    }

    fun validateEmail(value: String): String? {
        return when {
            value.isBlank() -> "Email perlu diisi nih"
            !emailRegex.matches(value) -> "Email-nya kayaknya kurang valid deh"
            else -> null
        }
    }

    fun validatePassword(value: String): String? {
        return when {
            value.isBlank() -> "Kata sandi jangan sampai lupa diisi"
            value.length < 8 -> "Kata sandi minimal 8 karakter ya biar aman"
            else -> null
        }
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): String? {
        return when {
            confirmPassword.isBlank() -> "Konfirmasi kata sandi-nya belum diisi"
            confirmPassword != password -> "Ups, kata sandi yang dikonfirmasi gak sama"
            else -> null
        }
    }
}

