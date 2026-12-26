# QuestFirebase_0033

Aplikasi Android untuk menambah, melihat, mengedit, dan menghapus data siswa di Firebase Cloud Firestore.

## Menjalankan aplikasi

1. Buka proyek di Android Studio dan pasang Android SDK 37.
2. Letakkan `google-services.json` dari proyek Firebase yang terdaftar untuk `com.mamay.firebaseug` di folder `app/`. Aplikasi membutuhkan akses baca dan tulis ke koleksi `siswa`.
3. Jalankan konfigurasi `app` di emulator atau perangkat Android.

## Hasil pengujian

Pengujian menggunakan emulator Android dan Cloud Firestore Emulator dengan data sintetis **Dina Uji**. Semua screenshot menampilkan layar penuh berukuran 1344 × 2992 piksel.

### Tambah dan tampilkan siswa

Ketuk **+** untuk membuka formulir. Tombol **Submit** aktif setelah nama, alamat, dan nomor telepon terisi. Setelah disimpan, Dina Uji muncul di daftar.

| Daftar awal | Formulir kosong | Formulir terisi | Setelah disimpan |
| --- | --- | --- | --- |
| ![Daftar siswa kosong](docs/screenshots/daftar-awal.png) | ![Tombol Submit belum aktif](docs/screenshots/tambah.png) | ![Formulir Dina Uji dengan tombol Submit aktif](docs/screenshots/formulir-terisi.png) | ![Dina Uji muncul di daftar](docs/screenshots/setelah-submit.png) |

### Lihat detail dan edit siswa

Ketuk kartu siswa untuk melihat detail, lalu ketuk ikon pensil. Ubah alamat dari **Bantul** menjadi **Bantul Kota** dan tekan **Submit**. Daftar menampilkan alamat baru.

| Detail siswa | Formulir edit | Alamat baru | Setelah disimpan |
| --- | --- | --- | --- |
| ![Detail Dina Uji](docs/screenshots/detail.png) | ![Formulir edit berisi data awal](docs/screenshots/edit.png) | ![Alamat diubah menjadi Bantul Kota](docs/screenshots/edit-terisi.png) | ![Daftar menampilkan alamat baru](docs/screenshots/setelah-edit.png) |

### Hapus siswa

Buka kembali detail siswa dan ketuk **Hapus**. Pilihan **Tidak** membatalkan penghapusan dan mempertahankan data. Setelah memilih **Ya** pada percobaan berikutnya, daftar kembali kosong.

| Detail setelah edit | Konfirmasi hapus | Setelah dihapus |
| --- | --- | --- |
| ![Alamat baru tersimpan pada detail siswa](docs/screenshots/detail-edit.png) | ![Dialog konfirmasi dengan pilihan Tidak dan Ya](docs/screenshots/konfirmasi-hapus.png) | ![Daftar kosong setelah Dina Uji dihapus](docs/screenshots/setelah-hapus.png) |
