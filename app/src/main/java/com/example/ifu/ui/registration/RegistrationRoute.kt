package com.example.ifu.ui.registration

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun RegistrationRoute(
    viewModel: RegistrationViewModel = viewModel()
) {
    RegistrationScreen(
        uiState = viewModel.uiState,
        jenisKelaminOptions = viewModel.jenisKelaminOptions,
        hobiOptions = viewModel.hobiOptions,
        programStudiOptions = viewModel.programStudiOptions,
        onNamaChange = viewModel::onNamaChange,
        onEmailChange = viewModel::onEmailChange,
        onKataSandiChange = viewModel::onKataSandiChange,
        onKonfirmasiKataSandiChange = viewModel::onKonfirmasiKataSandiChange,
        onJenisKelaminSelected = viewModel::onJenisKelaminSelected,
        onHobiChecked = viewModel::onHobiChecked,
        onProgramStudiSelected = viewModel::onProgramStudiSelected,
        onSubmit = viewModel::submitForm,
        onReset = viewModel::resetForm,
        onDismissDialog = viewModel::dismissDialog
    )
}

