# Plesiran Yuk - Aplikasi Pemesanan Tiket Wisata Nusantara

Proyek ini dibuat untuk memenuhi tugas **Ujian Akhir Semester (UAS)** mata kuliah **Pemrograman Berorientasi Objek (SI403)** di Universitas Siber Asia.

## 📋 Informasi Mahasiswa & Kelas

| Informasi | Keterangan |
| :--- | :--- |
| **Kode Kelas** | SI403 |
| **Mata Kuliah** | Pemrograman Berorientasi Objek |
| **Dosen Pengajar** | Dr. Fauziah, S.Kom., M.M.S.I. |
| **Universitas** | Universitas Siber Asia |
| **Nama Mahasiswa** | Angga Alfiansah |
| **NIM** | 240101010032 |

---

## 🚀 Fitur Unggulan Aplikasi

1. **Multiple Origin / Titik Keberangkatan Dinamis**:
   - Memilih asal keberangkatan langsung melalui **Dropdown (`JComboBox`)** di pojok kanan atas aplikasi.
   - Pilihan origin (misal: Jakarta, Surabaya, Bandung) dan daftar destinasi terkait dibaca dari **JSON Array (`destinations.json`)**.
2. **Pilihan Kota Tujuan Dinamis**:
   - Memilih kota tujuan otomatis memperbarui tampilan paket wisata, galeri slideshow foto tempat wisata ikonik, serta rincian harga tiket.
3. **Konfigurasi Eksternal Root Array (`destinations.json`)**:
   - Data origin, kota destinasi, harga tiket, dan file gambar disimpan dalam format JSON Array `[...]` di `destinations.json`.
   - Data dapat diedit atau ditambah tanpa perlu mengubah/mengompilasi ulang kode program Java.
4. **Slideshow Foto Wisata Ikonik Interaktif**:
   - Menampilkan galeri foto tempat wisata ikonik kota tujuan secara otomatis (*Autoplay* 4 detik).
5. **Kalkulasi Otomatis Real-time**:
   - Total bayar dihitung secara otomatis secara *real-time* saat jumlah tiket Dewasa/Anak-anak atau durasi hari wisata diubah.
6. **Pencatatan Transaksi (File I/O)**:
   - Setiap transaksi yang diproses secara otomatis mencetak bukti pembayaran dan menyimpan log riwayatnya ke file `transaksi.txt`.

---

## 📂 Struktur Direktori Proyek

```text
uas-pbo-unsia/
├── src/
│   ├── App.java           # GUI Swing Utama dan alur eksekusi aplikasi
│   ├── Destination.java   # Model data Kota Destinasi & tarif tiket
│   ├── Transaction.java   # Model data Transaksi & penformatan Invoice
│   ├── ConfigHandler.java # Parser JSON eksternal mandiri Multiple Origin (Pure Java)
│   └── FileHandler.java   # Pencatat riwayat transaksi ke transaksi.txt
├── images/                # Aset gambar foto tempat wisata ikonik
│   ├── bandung_tangkuban.jpg
│   ├── bandung_kawahputih.jpg
│   ├── jogja_borobudur.jpg
│   ├── jogja_prambanan.jpg
│   ├── bali_tanahlot.jpg
│   ├── bali_uluwatu.jpg
│   ├── lombok_rinjani.jpg
│   └── lombok_gili.jpg
├── destinations.json      # File konfigurasi data multiple origin & kota (JSON Array)
├── transaksi.txt          # File log hasil transaksi pemesanan
└── README.md              # Dokumentasi proyek
```

---

## 💻 Cara Menjalankan Aplikasi

1. Pastikan **Java Development Kit (JDK)** telah terinstal di komputer Anda (versi 8 atau lebih baru).
2. Buka terminal (atau Command Prompt / PowerShell) dan arahkan ke folder proyek `uas-pbo-unsia`:
   ```bash
   cd uas-pbo-unsia
   ```
3. Kompilasi seluruh berkas kode sumber Java di dalam folder `src/`:
   ```bash
   javac src/*.java -d bin
   ```
4. Jalankan aplikasi menggunakan perintah `java`:
   ```bash
   java -cp bin App
   ```

---

_Dibuat dengan dedikasi untuk Ujian Akhir Semester Pemrograman Berorientasi Objek._
