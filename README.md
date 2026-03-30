# IF-U — Form Registrasi Buka Bersama

Aplikasi Android berbasis **Kotlin** dan **Jetpack Compose** untuk form registrasi acara buka bersama **IF-U (Iftar with You)** bersama **UKM UFP**.

## Ringkasan

Proyek ini dibuat dengan pendekatan **MVVM** dan **state hoisting**. Tampilan utamanya memakai gaya **glassmorphism modern** dengan kartu transparan seperti kaca, placeholder banner acara, validasi real-time, kontrol pilihan, dialog ringkasan, dan aksi **long press reset** pada tombol submit.

## Fitur Utama

- Form registrasi dengan `OutlinedTextField`:
  - Nama
  - Email
  - Password
  - Confirm Password
- Validasi real-time:
  - Field tidak boleh kosong
  - Format email harus valid
  - Confirm Password harus sama dengan Password
- `RadioButton` untuk jenis kelamin
- `Checkbox` untuk hobi:
  - Nonton drakor
  - Membaca
  - Dengerin Musik
- `DropdownMenu` untuk pilihan program studi
- Tombol submit hanya aktif jika:
  - seluruh field valid
  - jenis kelamin dipilih
  - minimal 1 hobi dipilih
- `AlertDialog` untuk menampilkan ringkasan data saat submit
- `combinedClickable` pada tombol submit:
  - tap biasa → submit
  - long press → reset seluruh form

## Arsitektur

Struktur utama proyek:

- `app/src/main/java/com/example/ifu/MainActivity.kt` → entry point aplikasi
- `app/src/main/java/com/example/ifu/ui/theme/` → warna dan tema Compose
- `app/src/main/java/com/example/ifu/ui/registration/RegistrationUiState.kt` → state UI
- `app/src/main/java/com/example/ifu/ui/registration/RegistrationValidator.kt` → validasi form
- `app/src/main/java/com/example/ifu/ui/registration/RegistrationViewModel.kt` → business logic MVVM
- `app/src/main/java/com/example/ifu/ui/registration/RegistrationRoute.kt` → penghubung `ViewModel` ke layar
- `app/src/main/java/com/example/ifu/ui/registration/RegistrationScreen.kt` → UI Compose stateless berbasis state hoisting

## State Hoisting

State form disimpan di `RegistrationViewModel` melalui `RegistrationUiState`, lalu diteruskan ke `RegistrationScreen()` bersama callback event seperti:

- `onNameChange`
- `onEmailChange`
- `onPasswordChange`
- `onConfirmPasswordChange`
- `onGenderSelected`
- `onHobbyChecked`
- `onProgramStudySelected`
- `onSubmit`
- `onReset`

Dengan pola ini, UI tetap bersih, mudah diuji, dan logic tidak bercampur dengan komponen tampilan.

## Teknologi

- Kotlin
- Jetpack Compose
- Material 3
- Android ViewModel
- Gradle Kotlin DSL

## Menjalankan Proyek

> Proyek ini sudah disesuaikan agar memakai konfigurasi Gradle yang ada di repository.

### Build debug

```powershell
.\gradlew.bat :app:assembleDebug
```

### Menjalankan unit test

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

## Hasil Validasi yang Diterapkan

- Nama kosong → error merah di bawah field
- Email kosong / format salah → error merah di bawah field
- Password kosong / terlalu pendek → error merah di bawah field
- Confirm Password kosong / tidak cocok → error merah di bawah field
- Submit dinonaktifkan bila syarat form belum terpenuhi

## Catatan Desain

UI memakai nuansa:

- latar gradient lembut
- efek glow dekoratif
- kartu semi-transparan bergaya kaca
- visual modern ala 2026

Placeholder banner di bagian atas bisa diganti dengan poster resmi acara IF-U kapan saja tanpa mengubah arsitektur form.

## Pengujian

Sudah ditambahkan unit test untuk:

- validator email dan konfirmasi password
- skenario submit valid
- skenario submit invalid
- reset form

## Pengembangan Lanjutan

Beberapa peningkatan yang bisa ditambahkan nanti:

- menyimpan data registrasi ke local database / Firebase
- upload poster asli pada banner acara
- menambahkan Compose UI Test untuk interaksi form
- menambahkan snackbar sukses setelah submit

## Authoring Notes

Project branding:

- **Nama aplikasi:** IF-U
- **Acara:** Iftar with You
- **Partner:** UKM UFP

