@file:OptIn(
    androidx.compose.foundation.ExperimentalFoundationApi::class,
    androidx.compose.foundation.layout.ExperimentalLayoutApi::class,
    androidx.compose.material3.ExperimentalMaterial3Api::class
)

package com.example.ifu.ui.registration

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.ifu.ui.theme.AuroraBlue
import com.example.ifu.ui.theme.ElectricPurple
import com.example.ifu.ui.theme.ErrorRed
import com.example.ifu.ui.theme.FrostWhite
import com.example.ifu.ui.theme.GlassStroke
import com.example.ifu.ui.theme.MidnightBlue
import com.example.ifu.ui.theme.SoftLilac
import com.example.ifu.ui.theme.SunsetPink

@Composable
fun RegistrationScreen(
    uiState: RegistrationUiState,
    jenisKelaminOptions: List<String>,
    hobiOptions: List<String>,
    programStudiOptions: List<String>,
    onNamaChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onKataSandiChange: (String) -> Unit,
    onKonfirmasiKataSandiChange: (String) -> Unit,
    onJenisKelaminSelected: (String) -> Unit,
    onHobiChecked: (String, Boolean) -> Unit,
    onProgramStudiSelected: (String) -> Unit,
    onSubmit: () -> Unit,
    onReset: () -> Unit,
    onDismissDialog: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(MidnightBlue, ElectricPurple.copy(alpha = 0.85f), SoftLilac)
                )
            )
    ) {
        DecorativeGlow(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 20.dp, start = 20.dp),
            color = AuroraBlue
        )
        DecorativeGlow(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 90.dp, end = 8.dp),
            color = SunsetPink
        )
        DecorativeGlow(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp),
            color = ElectricPurple
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item { EventBannerPlaceholder() }
            item {
                GlassFormCard {
                    FormHeader()
                    Spacer(modifier = Modifier.height(20.dp))

                    ValidatedTextField(
                        value = uiState.nama,
                        label = "Nama Lengkap",
                        error = uiState.errorNama,
                        keyboardType = KeyboardType.Text,
                        onValueChange = onNamaChange
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    ValidatedTextField(
                        value = uiState.email,
                        label = "Email",
                        error = uiState.errorEmail,
                        keyboardType = KeyboardType.Email,
                        onValueChange = onEmailChange
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    ValidatedTextField(
                        value = uiState.kataSandi,
                        label = "Kata Sandi",
                        error = uiState.errorKataSandi,
                        keyboardType = KeyboardType.Password,
                        isPassword = true,
                        onValueChange = onKataSandiChange
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    ValidatedTextField(
                        value = uiState.konfirmasiKataSandi,
                        label = "Konfirmasi Kata Sandi",
                        error = uiState.errorKonfirmasiKataSandi,
                        keyboardType = KeyboardType.Password,
                        isPassword = true,
                        onValueChange = onKonfirmasiKataSandiChange
                    )

                    Spacer(modifier = Modifier.height(18.dp))
                    SectionTitle("Jenis Kelamin")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        jenisKelaminOptions.forEach { jenisKelamin ->
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = uiState.jenisKelamin == jenisKelamin,
                                    onClick = { onJenisKelaminSelected(jenisKelamin) }
                                )
                                Text(
                                    text = jenisKelamin,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = FrostWhite
                                )
                            }
                        }
                    }
                    if (uiState.jenisKelamin == null) {
                        HelperText("Pilih salah satu dong biar ku tahu.")
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    SectionTitle("Apa Hobi-mu?")
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        hobiOptions.forEach { hobi ->
                            HobbyChip(
                                label = hobi,
                                checked = hobi in uiState.hobiTerpilih,
                                onCheckedChange = { checked -> onHobiChecked(hobi, checked) }
                            )
                        }
                    }
                    if (uiState.hobiTerpilih.isEmpty()) {
                        HelperText("Minimal pilih satu hobi ya!")
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    SectionTitle("Program Studi")
                    ProgramStudyDropdown(
                        selectedValue = uiState.programStudiTerpilih,
                        options = programStudiOptions,
                        onValueSelected = onProgramStudiSelected
                    )

                    Spacer(modifier = Modifier.height(24.dp))
                    SubmitButton(
                        enabled = uiState.bisaDikirim,
                        onClick = onSubmit,
                        onLongClick = onReset
                    )
                }
            }
        }
    }

    if (uiState.tampilkanRingkasan) {
        SummaryDialog(uiState = uiState, onDismiss = onDismissDialog)
    }
}

@Composable
private fun DecorativeGlow(
    modifier: Modifier = Modifier,
    color: Color
) {
    Box(
        modifier = modifier
            .size(180.dp)
            .blur(80.dp)
            .background(color.copy(alpha = 0.45f), CircleShape)
    )
}

@Composable
private fun EventBannerPlaceholder() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp)),
        shape = RoundedCornerShape(30.dp),
        color = FrostWhite.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, GlassStroke)
    ) {
        AsyncImage(
            model = "android.resource://com.example.ifu/drawable/banner",
            contentDescription = "Banner IF-U 2026",
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun GlassFormCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(32.dp),
        color = Color.White.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, GlassStroke)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.14f),
                            Color.White.copy(alpha = 0.07f)
                        )
                    )
                )
                .padding(22.dp),
            content = content
        )
    }
}

@Composable
private fun FormHeader() {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = "Daftar Buka Bersama IF-U 2026",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = FrostWhite
        )
        Text(
            text = "Yuk isi data dirimu biar bisa rame-rame buka puasa bareng UKM UFP! 🌙",
            style = MaterialTheme.typography.bodyMedium,
            color = FrostWhite.copy(alpha = 0.85f)
        )
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        color = FrostWhite
    )
    Spacer(modifier = Modifier.height(8.dp))
}

@Composable
private fun ValidatedTextField(
    value: String,
    label: String,
    error: String?,
    keyboardType: KeyboardType,
    isPassword: Boolean = false,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        isError = error != null,
        singleLine = true,
        visualTransformation = if (isPassword) {
            PasswordVisualTransformation()
        } else {
            VisualTransformation.None
        },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(20.dp)
    )
    if (error != null) {
        Text(
            text = error,
            modifier = Modifier.padding(start = 4.dp, top = 6.dp),
            color = ErrorRed,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun HelperText(text: String) {
    Text(
        text = text,
        modifier = Modifier.padding(top = 6.dp, start = 4.dp),
        color = ErrorRed,
        style = MaterialTheme.typography.bodySmall
    )
}

@Composable
private fun HobbyChip(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier.combinedClickable(onClick = { onCheckedChange(!checked) }),
        shape = RoundedCornerShape(18.dp),
        color = if (checked) AuroraBlue.copy(alpha = 0.28f) else Color.White.copy(alpha = 0.10f),
        border = BorderStroke(
            1.dp,
            if (checked) AuroraBlue.copy(alpha = 0.9f) else GlassStroke
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = label,
                color = FrostWhite,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun ProgramStudyDropdown(
    selectedValue: String?,
    options: List<String>,
    onValueSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selectedValue.orEmpty(),
            onValueChange = {},
            modifier = Modifier
                .menuAnchor(
                    type = androidx.compose.material3.MenuAnchorType.PrimaryNotEditable,
                    enabled = true
                )
                .fillMaxWidth(),
            label = { Text("Program Studi") },
            placeholder = { Text("Pilih program studi yang kamu ambil") },
            readOnly = true,
            singleLine = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            shape = RoundedCornerShape(20.dp)
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onValueSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun SubmitButton(
    enabled: Boolean,
    onClick: () -> Unit,
    onLongClick: () -> Unit
) {
    val buttonBrush = if (enabled) {
        Brush.horizontalGradient(listOf(AuroraBlue, ElectricPurple, SunsetPink))
    } else {
        Brush.horizontalGradient(
            listOf(
                Color.Gray.copy(alpha = 0.65f),
                Color.DarkGray.copy(alpha = 0.65f)
            )
        )
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                role = Role.Button,
                onClick = { if (enabled) onClick() },
                onLongClick = onLongClick
            ),
        color = Color.Transparent,
        shadowElevation = 10.dp,
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .background(buttonBrush, RoundedCornerShape(24.dp))
                .padding(vertical = 16.dp, horizontal = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = if (enabled) "Kirim Daftar" else "Isi Form Dulu Sebelum Kirim",
                color = FrostWhite,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Tekan lama untuk reset semuanya",
                color = FrostWhite.copy(alpha = 0.88f),
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SummaryDialog(
    uiState: RegistrationUiState,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Mantap! Data-mu Sudah Masuk 🎉") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SummaryRow("Nama", uiState.nama)
                SummaryRow("Email", uiState.email)
                SummaryRow("Jenis Kelamin", uiState.jenisKelamin.orEmpty())
                SummaryRow(
                    "Hobi",
                    uiState.hobiTerpilih.joinToString(", ").ifBlank { "Belum dipilih" }
                )
                SummaryRow(
                    "Program Studi",
                    uiState.programStudiTerpilih ?: "Belum dipilih"
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Tutup")
            }
        }
    )
}

@Composable
private fun SummaryRow(label: String, value: String) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
