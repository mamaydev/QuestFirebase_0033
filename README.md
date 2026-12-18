# QuestFirebase_0033

Aplikasi praktikum Android untuk menampilkan daftar siswa dan menambahkan data siswa ke Firebase Cloud Firestore.

## Menjalankan aplikasi

1. Buka proyek di Android Studio dan pasang Android SDK 37.
2. Letakkan `google-services.json` dari proyek Firebase yang terdaftar untuk `com.mamay.firebaseug` di folder `app/`. Aplikasi membutuhkan akses baca dan tulis ke koleksi `siswa`.
3. Jalankan konfigurasi `app` di emulator atau perangkat Android.

## Hasil pengujian di emulator

| Daftar awal | Formulir kosong | Formulir terisi | Daftar setelah Submit |
| --- | --- | --- | --- |
| ![Daftar awal sebelum data ditambahkan](docs/screenshots/daftar-awal.png) | ![Formulir kosong dengan tombol Submit nonaktif](docs/screenshots/tambah.png) | ![Formulir terisi dengan tombol Submit aktif](docs/screenshots/formulir-terisi.png) | ![Data sintetis Siswa Uji tampil di daftar](docs/screenshots/setelah-submit.png) |

Setelah `Submit`, data sintetis **Siswa Uji** tersimpan di Firestore dan muncul di daftar. Ketukan pada baris siswa tetap berada di halaman daftar.
