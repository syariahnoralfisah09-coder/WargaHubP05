# WargaHub P05

Aplikasi Android untuk mencatat laporan warga secara lokal (Praktikum 05 Pemrograman Mobile).

**Nama:** Syariah Nor Alfisah  
**NIM:** 240104040130  
**Kelas:** TI 24 A, Teknologi Informasi, UIN Antasari Banjarmasin  
**Dosen pengampu:** Muhayat, M.IT

## Alat
Android Studio, Kotlin, XML Views, ViewBinding, Room 3.0.3, SharedPreferences. Diuji pada emulator Small Phone API 26.

## Cara Menjalankan
1. Buka proyek di Android Studio.
2. Tunggu Gradle Sync selesai.
3. Pilih emulator (minimal API 26), lalu Run.

## Fitur
- Menambah dan menampilkan laporan (judul, kategori, deskripsi)
- Tombol hapus laporan
- Menyimpan nama pengguna di halaman Pengaturan

## Alur Data
`Activity → ViewModel → LaporanRepository → LaporanDao → Room/SQLite`

Daftar diperbarui melalui Flow. Nama pengguna disimpan dari Activity Pengaturan ke SharedPreferences.

## Keterbatasan
- Belum ada fitur ubah laporan, pesan daftar kosong, dan konfirmasi hapus.
- Validasi baru memeriksa kolom kosong.
- Belum ada pengaturan urutan daftar.
- Hapus dan persistensi setelah *force stop* belum diuji.

## Refleksi
SharedPreferences cocok untuk data kecil berbentuk key–value, sedangkan Room cocok untuk daftar laporan yang dikelola berdasarkan primary key. `apply` menulis secara asinkron; `commit` menulis sinkron dan mengembalikan hasil berhasil atau gagal.

## Bukti Pengujian
| Daftar kosong | Form kosong | Form terisi | Satu laporan |
|---|---|---|---|
| ![](screenshots/01-daftar-kosong.png) | ![](screenshots/02-form-kosong.png) | ![](screenshots/03-form-terisi.png) | ![](screenshots/04-satu-laporan.png) |

| Dua laporan | Pengaturan | Nama tersimpan |
|---|---|---|
| ![](screenshots/05-dua-laporan.png) | ![](screenshots/06-pengaturan.png) | ![](screenshots/07-nama-tersimpan.png) |
