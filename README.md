# EVENTRA — Campus Event Risk & Readiness System

EVENTRA membantu panitia kampus memantau tugas, progres divisi, dan risiko kesiapan acara melalui aplikasi desktop Java Swing.

## Fitur
- Login demo untuk masuk ke aplikasi.
- Dashboard ringkasan total tugas, tugas selesai, progres keseluruhan, dan tingkat risiko.
- Monitoring progres lima divisi: Acara, Logistik, Publikasi, Konsumsi, dan Keamanan.
- Tambah tugas dengan validasi nama, divisi, dan prioritas.
- Ubah status tugas menjadi selesai/belum selesai.
- Rekomendasi tindakan berdasarkan tingkat kesiapan.

## Teknologi
- Java 17
- Apache Maven
- Java Swing
- Apache NetBeans (dapat membuka folder Maven project)

## Menjalankan
1. Buka folder `PROJECTEVENTRA` sebagai Maven Project di Apache NetBeans.
2. Pastikan JDK 17 atau lebih baru terpasang.
3. Jalankan main class `eventra.EventraApp`.

Alternatif melalui terminal dari folder `PROJECTEVENTRA`:
```bash
mvn clean compile
mvn exec:java
```

## Akun demo
- Username: `admin`
- Password: `eventra123`

## Materi dasar pemrograman yang diterapkan
- Variabel dan tipe data: `int`, `String`, `boolean`.
- Operator aritmatika dan perbandingan untuk menghitung progres dan menentukan risiko.
- Percabangan `if/else` untuk validasi dan level risiko.
- `switch` untuk rekomendasi tindakan.
- Perulangan `for` untuk menghitung dan menampilkan data tugas/divisi.
- Array untuk daftar divisi dan `ArrayList` untuk menyimpan tugas.
- Event handling melalui `ActionListener` pada tombol.
- Exception handling melalui `try/catch`, `NumberFormatException`, dan `IllegalArgumentException`.

## Batasan versi ini
Data tugas disimpan di memori dan akan kembali ke data awal saat aplikasi ditutup. Database, autentikasi multi-user, edit/hapus tugas, dan ekspor laporan belum termasuk dalam versi awal.
