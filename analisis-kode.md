# Kumpulan Laporan Tugas Pemrograman Berorientasi Objek
## Analisis Kode Program Ujian Akhir Semester (UAS) - Plesiran Yuk

| | |
| :--- | :--- |
| **Kode Kelas** | SI403 |
| **Mata Kuliah** | Pemrograman Berorientasi Objek |
| **Dosen Pengajar** | Dr. Fauziah, S.Kom., M.M.S.I. |
| **Universitas** | Universitas Siber Asia |
| **Nama Mahasiswa** | Angga Alfiansah |
| **NIM** | 240101010032 |

<div style="page-break-after: always;"></div>

# Analisis Kode Program Java - Aplikasi Plesiran Yuk

Dokumen ini berisi analisis baris demi baris serta penjelasan maksud dan tujuan untuk kelima berkas kode Java yang menyusun aplikasi **Plesiran Yuk - Aplikasi Pemesanan Tiket Wisata Nusantara**. Aplikasi ini menerapkan prinsip-prinsip Pemrograman Berorientasi Objek (PBO) seperti **Enkapsulasi, Abstraksi, Pewarisan (Inheritance), dan Polimorfisme**, serta penanganan berkas (File I/O) dan parsing konfigurasi berbasis JSON secara mandiri.

---

## 1. Kelas Destination (`Destination.java`)

### Kode Sumber
```java
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Kelas Model untuk merepresentasikan Kota Destinasi Wisata.
 * Menampung atribut informasi nama kota, tarif tiket dewasa & anak-anak,
 * deskripsi paket wisata, serta daftar jalur foto galeri.
 *
 * Menerapkan prinsip Enkapsulasi dalam Pemrograman Berorientasi Objek (PBO).
 */
public class Destination {

    // Atribut privat (Enkapsulasi Data)
    private String cityName;
    private int priceAdult;
    private int priceChild;
    private String description;
    private List<String> images;

    /**
     * Konstruktor utama untuk membuat objek Destination.
     *
     * @param cityName    Nama kota destinasi wisata
     * @param priceAdult  Tarif tiket dewasa per hari
     * @param priceChild  Tarif tiket anak-anak per hari
     * @param description Deskripsi paket wisata
     * @param images      Daftar jalur file gambar galeri tempat wisata
     */
    public Destination(String cityName, int priceAdult, int priceChild, String description, List<String> images) {
        this.cityName = cityName;
        this.priceAdult = priceAdult;
        this.priceChild = priceChild;
        this.description = (description != null) ? description : "";
        this.images = (images != null) ? images : new ArrayList<>();
    }

    // --- Getter dan Setter ---

    /**
     * Mengembalikan nama kota destinasi.
     */
    public String getCityName() {
        return cityName;
    }

    /**
     * Mengubah nama kota destinasi.
     */
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    /**
     * Mengembalikan harga tiket dewasa per hari.
     */
    public int getPriceAdult() {
        return priceAdult;
    }

    /**
     * Mengubah harga tiket dewasa per hari.
     */
    public void setPriceAdult(int priceAdult) {
        this.priceAdult = priceAdult;
    }

    /**
     * Mengembalikan harga tiket anak-anak per hari.
     */
    public int getPriceChild() {
        return priceChild;
    }

    /**
     * Mengubah harga tiket anak-anak per hari.
     */
    public void setPriceChild(int priceChild) {
        this.priceChild = priceChild;
    }

    /**
     * Mengembalikan deskripsi paket wisata.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Mengubah deskripsi paket wisata.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Mengembalikan daftar jalur foto tempat wisata.
     */
    public List<String> getImages() {
        return images;
    }

    /**
     * Mengubah daftar jalur foto tempat wisata.
     */
    public void setImages(List<String> images) {
        this.images = images;
    }

    // --- Helper Format Mata Uang ---

    /**
     * Mengembalikan format tarif tiket dewasa dalam mata uang Rupiah (misal: Rp150.000).
     */
    public String getFormattedPriceAdult() {
        return formatRupiah(priceAdult);
    }

    /**
     * Mengembalikan format tarif tiket anak-anak dalam mata uang Rupiah (misal: Rp90.000).
     */
    public String getFormattedPriceChild() {
        return formatRupiah(priceChild);
    }

    /**
     * Utility statis untuk memformat angka nominal ke standar mata uang Rupiah (id-ID).
     *
     * @param amount Jumlah nominal uang dalam integer
     * @return String hasil format Rupiah tanpa pecahan sen (,00)
     */
    public static String formatRupiah(int amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        return formatter.format(amount).replace(",00", "");
    }

    @Override
    public String toString() {
        return cityName;
    }
}
```

### Maksud dan Tujuan Kode
* **Maksud**: Kelas `Destination` adalah kelas model (POJO - Plain Old Java Object) yang digunakan untuk mendefinisikan struktur data dari sebuah kota tujuan wisata (destinasi), yang meliputi nama kota (`cityName`), harga tiket dewasa (`priceAdult`), harga tiket anak-anak (`priceChild`), penjelasan paket (`description`), serta kumpulan foto tempat wisata (`images`).
* **Tujuan**: Menerapkan konsep **Enkapsulasi** dengan menyembunyikan detail atribut menggunakan hak akses `private`, lalu membukanya melalui metode getter dan setter publik. Kelas ini juga menyediakan fungsi utilitas untuk memformat data numerik mentah menjadi format representasi mata uang Rupiah (`formatRupiah`) agar tampilan harga di GUI Swing terlihat rapi dan profesional.

### Analisa Per Baris
* **Baris 1**: `import java.text.NumberFormat;` — Mengimpor pustaka pembantu pemformatan angka/mata uang agar sesuai dengan standar regional tertentu.
* **Baris 2**: `import java.util.ArrayList;` — Mengimpor pustaka array dinamis untuk menangani instansiasi list kosong jika tidak ada input.
* **Baris 3**: `import java.util.List;` — Mengimpor antarmuka `List` untuk mengelola tipe koleksi data terurut seperti daftar file gambar.
* **Baris 4**: `import java.util.Locale;` — Mengimpor kelas `Locale` untuk menentukan kode negara pemformatan regional (id-ID).
* **Baris 13**: `public class Destination {` — Mendeklarasikan kelas model `Destination` dengan visibilitas publik.
* **Baris 16**: `private String cityName;` — Mendeklarasikan variabel instansi penyimpan nama kota tujuan wisata (di-enkapsulasi).
* **Baris 17**: `private int priceAdult;` — Mendeklarasikan variabel instansi bertipe integer untuk harga tiket dewasa per hari.
* **Baris 18**: `private int priceChild;` — Mendeklarasikan variabel instansi bertipe integer untuk harga tiket anak-anak per hari.
* **Baris 19**: `private String description;` — Mendeklarasikan variabel instansi penyimpan deskripsi paket wisata.
* **Baris 20**: `private List<String> images;` — Mendeklarasikan variabel instansi bertipe `List` untuk menampung beberapa alamat/jalur file gambar.
* **Baris 31**: `public Destination(String cityName, int priceAdult, int priceChild, String description, List<String> images) {` — Mendeklarasikan konstruktor utama kelas dengan parameter inisialisasi lengkap.
* **Baris 32**: `this.cityName = cityName;` — Menyimpan parameter `cityName` ke variabel instansi menggunakan kata kunci `this` sebagai pembeda.
* **Baris 33**: `this.priceAdult = priceAdult;` — Menyimpan harga tiket dewasa dari parameter ke atribut objek.
* **Baris 34**: `this.priceChild = priceChild;` — Menyimpan harga tiket anak dari parameter ke atribut objek.
* **Baris 35**: `this.description = (description != null) ? description : "";` — Menyimpan deskripsi dengan proteksi null pointer (menggunakan operator ternary).
* **Baris 36**: `this.images = (images != null) ? images : new ArrayList<>();` — Menyimpan list gambar dengan proteksi null pointer agar bernilai array kosong alih-alih `null`.
* **Baris 37**: `}` — Penutup blok konstruktor.
* **Baris 44-46**: `public String getCityName() { return cityName; }` — Getter untuk mengambil nama kota.
* **Baris 51-53**: `public void setCityName(String cityName) { this.cityName = cityName; }` — Setter untuk mengubah nama kota.
* **Baris 58-60**: `public int getPriceAdult() { return priceAdult; }` — Getter untuk mengambil tarif dewasa.
* **Baris 65-67**: `public void setPriceAdult(int priceAdult) { this.priceAdult = priceAdult; }` — Setter untuk mengubah tarif dewasa.
* **Baris 72-74**: `public int getPriceChild() { return priceChild; }` — Getter untuk mengambil tarif anak-anak.
* **Baris 79-81**: `public void setPriceChild(int priceChild) { this.priceChild = priceChild; }` — Setter untuk mengubah tarif anak-anak.
* **Baris 86-88**: `public String getDescription() { return description; }` — Getter untuk mengambil deskripsi.
* **Baris 93-95**: `public void setDescription(String description) { this.description = description; }` — Setter untuk mengubah deskripsi.
* **Baris 100-102**: `public List<String> getImages() { return images; }` — Getter untuk mengambil daftar foto.
* **Baris 107-109**: `public void setImages(List<String> images) { this.images = images; }` — Setter untuk mengubah daftar foto.
* **Baris 116-118**: `public String getFormattedPriceAdult() { return formatRupiah(priceAdult); }` — Getter penolong untuk mengambil harga dewasa terformat Rupiah.
* **Baris 123-125**: `public String getFormattedPriceChild() { return formatRupiah(priceChild); }` — Getter penolong untuk mengambil harga anak terformat Rupiah.
* **Baris 133**: `public static String formatRupiah(int amount) {` — Mendeklarasikan fungsi utilitas statis (dapat dipanggil langsung tanpa instansiasi objek) untuk pemformatan mata uang Rupiah.
* **Baris 134**: `NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));` — Membuat pemformat mata uang berdasarkan standar lokal Indonesia (IDR).
* **Baris 135**: `return formatter.format(amount).replace(",00", "");` — Mengembalikan string terformat serta menghapus pecahan rupiah sen `,00` demi kesederhanaan angka.
* **Baris 136**: `}` — Penutup blok metode `formatRupiah`.
* **Baris 138**: `@Override` — Anotasi yang menandai bahwa metode di bawahnya meng-override metode milik superclass (`Object`).
* **Baris 139-141**: `public String toString() { return cityName; }` — Meng-override metode `toString()` agar mengembalikan nama kota. Sangat berguna saat objek dimasukkan ke dalam elemen dropdown atau daftar Swing lainnya.

---

<div style="page-break-after: always;"></div>

## 2. Kelas FileHandler (`FileHandler.java`)

### Kode Sumber
```java
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Kelas penangan persistensi File I/O untuk mencatat riwayat transaksi ke file teks eksternal (transaksi.txt).
 * Menggunakan mode append agar setiap transaksi baru ditambahkan ke bagian akhir file tanpa menghapus catatan terdahulu.
 */
public class FileHandler {

    private File logFile;

    /**
     * Konstruktor FileHandler.
     *
     * @param baseDir  Direktori dasar tempat file log disimpan
     * @param fileName Nama file log (misal: transaksi.txt)
     */
    public FileHandler(File baseDir, String fileName) {
        this.logFile = new File(baseDir, fileName);
    }

    /**
     * Mengembalikan objek File penunjuk log transaksi.
     */
    public File getLogFile() {
        return logFile;
    }

    /**
     * Menuliskan bukti invoice transaksi ke bagian akhir file log (append mode).
     *
     * @param transaction Objek transaksi yang akan dicatat
     * @return boolean true jika sukses mencatat, false jika terjadi kegagalan I/O
     */
    public boolean logTransaction(Transaction transaction) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile, true))) {
            writer.write(transaction.toInvoiceString());
            writer.write("\n\n");
            return true;
        } catch (IOException e) {
            System.err.println("Gagal mencatat log transaksi: " + e.getMessage());
            return false;
        }
    }
}
```

### Maksud dan Tujuan Kode
* **Maksud**: Kelas `FileHandler` bertanggung jawab menangani operasi File Input/Output (I/O) untuk program. Fungsi utamanya adalah merekam setiap invoice transaksi yang dibuat oleh pengguna ke dalam berkas log teks eksternal (`transaksi.txt`).
* **Tujuan**: Menerapkan konsep persistensi data secara lokal dan mandiri. Dengan memanfaatkan `FileWriter` dalam mode *append* (`true`), setiap catatan transaksi baru akan diletakkan di akhir file tanpa menimpa data transaksi yang sudah tersimpan sebelumnya. Penggunaan *try-with-resources* menjamin berkas ditutup otomatis untuk mencegah kebocoran memori (resource leaks).

### Analisa Per Baris
* **Baris 1**: `import java.io.BufferedWriter;` — Mengimpor penulis buffer teks untuk meningkatkan efisiensi penulisan ke disk.
* **Baris 2**: `import java.io.File;` — Mengimpor representasi file fisik dalam sistem penyimpanan lokal.
* **Baris 3**: `import java.io.FileWriter;` — Mengimpor kelas pembuka aliran penulisan file fisik.
* **Baris 4**: `import java.io.IOException;` — Mengimpor pengecualian sinyal I/O yang wajib ditangani (*Checked Exception*).
* **Baris 10**: `public class FileHandler {` — Mendeklarasikan kelas publik `FileHandler`.
* **Baris 12**: `private File logFile;` — Atribut privat penyimpan jalur berkas log transaksi.
* **Baris 20**: `public FileHandler(File baseDir, String fileName) {` — Konstruktor inisialisasi jalur file.
* **Baris 21**: `this.logFile = new File(baseDir, fileName);` — Membangun objek file dari direktori kerja dan nama berkas tujuan.
* **Baris 22**: `}` — Penutup konstruktor.
* **Baris 27-29**: `public File getLogFile() { return logFile; }` — Getter untuk mengakses objek file log transaksi.
* **Baris 37**: `public boolean logTransaction(Transaction transaction) {` — Mendeklarasikan metode untuk menulis data transaksi ke file.
* **Baris 38**: `try (BufferedWriter writer = new BufferedWriter(new FileWriter(logFile, true))) {` — Membuka writer menggunakan *try-with-resources*. Parameter `true` pada `FileWriter` menginstruksikan mode penambahan data (*append*).
* **Baris 39**: `writer.write(transaction.toInvoiceString());` — Menuliskan rincian faktur terformat dari objek transaksi ke file.
* **Baris 40**: `writer.write("\n\n");` — Menambahkan baris kosong ganda sebagai pemisah antar transaksi.
* **Baris 41**: `return true;` — Mengembalikan nilai `true` jika proses penulisan file berhasil tanpa kendala.
* **Baris 42**: `} catch (IOException e) {` — Menangkap galat jika berkas tidak bisa diakses, ditulis, atau dikunci sistem.
* **Baris 43**: `System.err.println("Gagal mencatat log transaksi: " + e.getMessage());` — Mencetak pesan peringatan kesalahan ke konsol sistem.
* **Baris 44**: `return false;` — Mengembalikan `false` yang mengindikasikan operasi pencatatan log gagal.
* **Baris 46**: `}` — Penutup blok metode `logTransaction`.

---

<div style="page-break-after: always;"></div>

## 3. Kelas Transaction (`Transaction.java`)

### Kode Sumber
```java
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Kelas Model untuk menampung dan mengolah data transaksi pemesanan tiket wisata.
 * Mendukung keberangkatan dinamis (Multiple Origin), multiplier durasi hari wisata,
 * serta kalkulasi otomatis diskon promosi 10% (min Rp 5jt) dan 15% (min Rp 15jt).
 *
 * Menerapkan prinsip Enkapsulasi & Abstraksi Logika Bisnis dalam PBO.
 */
public class Transaction {

    private String origin;
    private String customerName;
    private Destination destination;
    private int qtyAdult;
    private int qtyChild;
    private int durationDays;
    private String bookingDate;

    /**
     * Konstruktor utama objek Transaksi.
     *
     * @param origin       Kota asal keberangkatan yang dipilih
     * @param customerName Nama lengkap pemesan tiket
     * @param destination  Objek kota destinasi wisata yang dipesan
     * @param qtyAdult     Jumlah tiket dewasa
     * @param qtyChild     Jumlah tiket anak-anak
     * @param durationDays Durasi perjalanan wisata (dalam satuan hari)
     */
    public Transaction(String origin, String customerName, Destination destination, int qtyAdult, int qtyChild, int durationDays) {
        this.origin = (origin != null && !origin.trim().isEmpty()) ? origin : "Jakarta";
        this.customerName = customerName;
        this.destination = destination;
        this.qtyAdult = qtyAdult;
        this.qtyChild = qtyChild;
        this.durationDays = Math.max(1, durationDays);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.bookingDate = sdf.format(new Date());
    }

    // --- Getter Methods ---

    public String getOrigin() {
        return origin;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Destination getDestination() {
        return destination;
    }

    public int getQtyAdult() {
        return qtyAdult;
    }

    public int getQtyChild() {
        return qtyChild;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    // --- Calculation Methods (Logika Perhitungan Tarif & Diskon) ---

    /**
     * Menghitung total biaya tiket dewasa per 1 hari.
     */
    public int getTotalAdultPerDay() {
        return qtyAdult * destination.getPriceAdult();
    }

    /**
     * Menghitung total biaya tiket anak-anak per 1 hari.
     */
    public int getTotalChildPerDay() {
        return qtyChild * destination.getPriceChild();
    }

    /**
     * Menghitung subtotal kotor keseluruhan sebelum diskon (dikali durasi hari).
     */
    public int getSubtotal() {
        return (getTotalAdultPerDay() + getTotalChildPerDay()) * durationDays;
    }

    /**
     * Menentukan persentase diskon promo berdasarkan subtotal belanja:
     * - Subtotal >= Rp 15.000.000 -> Diskon 15%
     * - Subtotal >= Rp 5.000.000  -> Diskon 10%
     * - Subtotal < Rp 5.000.000   -> Diskon 0%
     */
    public int getDiscountPercent() {
        int subtotal = getSubtotal();
        if (subtotal >= 15_000_000) {
            return 15;
        } else if (subtotal >= 5_000_000) {
            return 10;
        }
        return 0;
    }

    /**
     * Menghitung nominal potongan diskon dalam integer Rupiah.
     */
    public int getDiscountAmount() {
        return (getSubtotal() * getDiscountPercent()) / 100;
    }

    /**
     * Menghitung total pembayaran bersih yang wajib dibayar pemesan (Subtotal - Diskon).
     */
    public int getTotalBayar() {
        return getSubtotal() - getDiscountAmount();
    }

    // --- Formatted Currency Getters ---

    public String getFormattedSubtotal() {
        return Destination.formatRupiah(getSubtotal());
    }

    public String getFormattedDiscountAmount() {
        return Destination.formatRupiah(getDiscountAmount());
    }

    public String getFormattedTotalBayar() {
        return Destination.formatRupiah(getTotalBayar());
    }

    /**
     * Menghasilkan rincian faktur/invoice pembayaran dalam bentuk teks terformat
     * untuk ditampilkan di dialog konfirmasi serta dicatat ke file log transaksi.txt.
     *
     * @return String format invoice resmi
     */
    public String toInvoiceString() {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================================\n");
        sb.append("               PLESIRAN YUK - BUKTI TIKET           \n");
        sb.append("====================================================\n");
        sb.append(" Waktu Transaksi : ").append(bookingDate).append("\n");
        sb.append(" Nama Pemesan    : ").append(customerName).append("\n");
        sb.append(" Keberangkatan   : ").append(origin).append("\n");
        sb.append(" Kota Tujuan     : ").append(destination.getCityName()).append("\n");
        sb.append(" Paket Wisata    : ").append(destination.getDescription()).append("\n");
        sb.append(" Durasi Wisata   : ").append(durationDays).append(" Hari\n");
        sb.append("----------------------------------------------------\n");
        sb.append(" Rincian Tiket Per Hari:\n");
        if (qtyAdult > 0) {
            sb.append(" - Tiket Dewasa   : ").append(qtyAdult).append(" x ")
              .append(destination.getFormattedPriceAdult()).append(" = ")
              .append(Destination.formatRupiah(getTotalAdultPerDay())).append(" /hari\n");
        }
        if (qtyChild > 0) {
            sb.append(" - Tiket Anak-anak: ").append(qtyChild).append(" x ")
              .append(destination.getFormattedPriceChild()).append(" = ")
              .append(Destination.formatRupiah(getTotalChildPerDay())).append(" /hari\n");
        }
        sb.append("----------------------------------------------------\n");
        sb.append(" Subtotal (").append(durationDays).append(" Hari) : ").append(getFormattedSubtotal()).append("\n");
        if (getDiscountPercent() > 0) {
            sb.append(" Diskon (").append(getDiscountPercent()).append("%)     : -")
              .append(getFormattedDiscountAmount()).append("\n");
        }
        sb.append(" TOTAL BAYAR     : ").append(getFormattedTotalBayar()).append("\n");
        sb.append("====================================================\n");
        sb.append("        Terima Kasih Telah Menggunakan Plesiran Yuk! \n");
        sb.append("====================================================\n");
        return sb.toString();
    }
}
```

### Maksud dan Tujuan Kode
* **Maksud**: Kelas `Transaction` berfungsi sebagai entitas data transaksi sekaligus tempat pemrosesan logika bisnis inti aplikasi. Objek ini merangkum data kota keberangkatan asal (`origin`), nama pemesan (`customerName`), objek relasi kota destinasi (`destination`), kuantitas tiket, durasi hari wisata, serta tanggal pemesanan.
* **Tujuan**: Memisahkan perhitungan matematis tarif tiket dari komponen visual GUI. Kelas ini memproses perkalian durasi hari, pembagian potongan diskon (10% jika transaksi mencapai minimal 5 juta Rupiah, dan 15% jika transaksi mencapai minimal 15 juta Rupiah), serta merakit struk invoice (`toInvoiceString`) secara terpusat untuk dipakai di GUI maupun File I/O.

### Analisa Per Baris
* **Baris 1**: `import java.text.SimpleDateFormat;` — Mengimpor utilitas pemformatan tanggal ke format string terstruktur.
* **Baris 2**: `import java.util.Date;` — Mengimpor objek representasi penunjuk waktu saat ini.
* **Baris 11**: `public class Transaction {` — Mendeklarasikan kelas publik `Transaction`.
* **Baris 13-19**: Mendeklarasikan variabel privat (enkapsulasi) meliputi `origin`, `customerName`, objek relasi `destination` (menggunakan tipe kelas `Destination`), jumlah tiket dewasa (`qtyAdult`), jumlah tiket anak-anak (`qtyChild`), durasi perjalanan (`durationDays`), dan string penampung tanggal pemesanan (`bookingDate`).
* **Baris 31**: `public Transaction(String origin, String customerName, Destination destination, int qtyAdult, int qtyChild, int durationDays) {` — Mendeklarasikan konstruktor kelas.
* **Baris 32**: `this.origin = (origin != null && !origin.trim().isEmpty()) ? origin : "Jakarta";` — Validasi agar kota asal keberangkatan tidak bernilai kosong atau spasi (menggunakan default `"Jakarta"`).
* **Baris 33-36**: Mengisi properti nama pemesan, tujuan, tiket dewasa, dan tiket anak dari parameter konstruktor.
* **Baris 37**: `this.durationDays = Math.max(1, durationDays);` — Memastikan durasi perjalanan minimal bernilai 1 hari untuk menghindari perkalian nol atau negatif.
* **Baris 39**: `SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");` — Inisialisasi pemformat tanggal dengan pola Tahun-Bulan-Tanggal Jam:Menit:Detik.
* **Baris 40**: `this.bookingDate = sdf.format(new Date());` — Membaca waktu sistem saat ini lalu menyimpannya dalam format yang telah ditentukan ke atribut `bookingDate`.
* **Baris 45-71**: Kumpulan metode getter untuk mengakses nilai parameter transaksi dari luar kelas.
* **Baris 78-80**: `public int getTotalAdultPerDay() { return qtyAdult * destination.getPriceAdult(); }` — Menghitung biaya tiket dewasa per hari (jumlah tiket dikali harga tiket destinasi).
* **Baris 85-87**: `public int getTotalChildPerDay() { return qtyChild * destination.getPriceChild(); }` — Menghitung biaya tiket anak-anak per hari.
* **Baris 92-94**: `public int getSubtotal() { return (getTotalAdultPerDay() + getTotalChildPerDay()) * durationDays; }` — Mengalikan total biaya tiket harian dengan multiplier durasi hari liburan.
* **Baris 102**: `public int getDiscountPercent() {` — Fungsi pengecekan diskon bertingkat.
* **Baris 103-109**: Logika percabangan: jika subtotal >= 15 juta Rupiah diskon sebesar 15%, jika >= 5 juta Rupiah diskon 10%, di luar itu 0%.
* **Baris 115-117**: `public int getDiscountAmount() { return (getSubtotal() * getDiscountPercent()) / 100; }` — Menghitung nominal diskon rupiah dari persentase diskon.
* **Baris 122-124**: `public int getTotalBayar() { return getSubtotal() - getDiscountAmount(); }` — Menghitung total bersih tagihan (subtotal dikurangi diskon).
* **Baris 128-138**: Kumpulan metode getter untuk mendapatkan string representasi nominal mata uang Rupiah dari subtotal, jumlah diskon, dan total bayar dengan memanggil utility statis `Destination.formatRupiah`.
* **Baris 146-180**: `public String toInvoiceString() { ... }` — Menggunakan `StringBuilder` untuk merakit layout kuitansi bukti pemesanan tiket resmi yang memuat rincian transaksi secara berurutan dan terstruktur.

---

<div style="page-break-after: always;"></div>

## 4. Kelas ConfigHandler (`ConfigHandler.java`)

### Kode Sumber
```java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Kelas penangan file konfigurasi eksternal (destinations.json).
 * Ditulis secara mandiri (Pure Java) tanpa pustaka pihak ketiga eksternal.
 *
 * Fitur Utama:
 * 1. Mendukung pembacaan & penyimpanan Multiple Origin berbasis root JSON Array ([...]).
 * 2. Parsing kedalaman objek JSON secara akurat (depth bracket tracking).
 * 3. Smart Path Resolver untuk memastikan file destinations.json selalu ditemukan.
 */
public class ConfigHandler {

    /**
     * Kelas pembantu internal untuk mengelompokkan paket destinasi per titik asal keberangkatan (Origin).
     */
    public static class OriginPackage {
        private String originName;
        private List<Destination> destinations;

        public OriginPackage(String originName, List<Destination> destinations) {
            this.originName = originName;
            this.destinations = (destinations != null) ? destinations : new ArrayList<>();
        }

        public String getOriginName() {
            return originName;
        }

        public List<Destination> getDestinations() {
            return destinations;
        }

        public void setDestinations(List<Destination> destinations) {
            this.destinations = destinations;
        }
    }

    private File configFile;
    private List<OriginPackage> originPackages = new ArrayList<>();
    private String selectedOrigin = "Jakarta";

    /**
     * Konstruktor ConfigHandler.
     *
     * @param fileName Nama file konfigurasi JSON (misal: destinations.json)
     */
    public ConfigHandler(String fileName) {
        this.configFile = resolveFile(fileName);
    }

    public File getConfigFile() {
        return configFile;
    }

    public File getBaseDir() {
        return configFile.getParentFile() != null ? configFile.getParentFile() : new File(".");
    }

    public String getOrigin() {
        return selectedOrigin;
    }

    public void setOrigin(String origin) {
        if (origin != null && !origin.trim().isEmpty()) {
            this.selectedOrigin = origin;
        }
    }

    public List<OriginPackage> getOriginPackages() {
        return originPackages;
    }

    /**
     * Mengembalikan daftar seluruh nama titik keberangkatan (Origin) yang tersedia di JSON.
     */
    public List<String> getOrigins() {
        List<String> origins = new ArrayList<>();
        for (OriginPackage pkg : originPackages) {
            origins.add(pkg.getOriginName());
        }
        return origins;
    }

    /**
     * Mengembalikan daftar kota destinasi wisata untuk origin tertentu.
     *
     * @param originName Nama origin (misal: "Jakarta", "Surabaya")
     * @return List objek Destination
     */
    public List<Destination> getDestinationsForOrigin(String originName) {
        for (OriginPackage pkg : originPackages) {
            if (pkg.getOriginName().equalsIgnoreCase(originName)) {
                return pkg.getDestinations();
            }
        }
        if (!originPackages.isEmpty()) {
            return originPackages.get(0).getDestinations();
        }
        return new ArrayList<>();
    }

    /**
     * Membaca dan mem-parsing isi file JSON (root Array atau root Object) ke dalam struktur OriginPackage.
     *
     * @return List objek Destination untuk origin pertama/default yang ditemukan
     */
    public List<Destination> loadDestinations() {
        originPackages.clear();

        if (!configFile.exists()) {
            System.err.println("File konfigurasi tidak ditemukan: " + configFile.getAbsolutePath());
            return new ArrayList<>();
        }

        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(configFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            System.err.println("Gagal membaca file konfigurasi: " + e.getMessage());
            return new ArrayList<>();
        }

        String json = content.toString().trim();

        // Cek struktur root JSON (Array [...] atau Single Object {...})
        if (json.startsWith("[")) {
            List<String> topLevelObjects = parseTopLevelJsonObjects(json);
            for (String objStr : topLevelObjects) {
                String orig = extractStringValue(objStr, "origin");
                if (orig.isEmpty()) {
                    orig = extractStringValue(objStr, "defaultOrigin");
                }
                if (orig.isEmpty()) {
                    orig = "Jakarta";
                }

                List<Destination> destList = parseDestinationsFromObject(objStr);
                originPackages.add(new OriginPackage(orig, destList));
            }
        } else {
            String orig = extractStringValue(json, "origin");
            if (orig.isEmpty()) {
                orig = extractStringValue(json, "defaultOrigin");
            }
            if (orig.isEmpty()) {
                orig = "Jakarta";
            }
            List<Destination> destList = parseDestinationsFromObject(json);
            originPackages.add(new OriginPackage(orig, destList));
        }

        if (!originPackages.isEmpty()) {
            this.selectedOrigin = originPackages.get(0).getOriginName();
            return originPackages.get(0).getDestinations();
        }

        return new ArrayList<>();
    }

    /**
     * Menyimpan kembali seluruh data Multiple Origin dan daftar destinasi ke file JSON dalam format root Array.
     *
     * @param destinations List destinasi yang diperbarui untuk origin yang sedang dipilih
     * @return boolean true jika sukses menyimpan
     */
    public boolean saveDestinations(List<Destination> destinations) {
        for (OriginPackage pkg : originPackages) {
            if (pkg.getOriginName().equalsIgnoreCase(selectedOrigin)) {
                pkg.setDestinations(destinations);
                break;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[\n");

        for (int i = 0; i < originPackages.size(); i++) {
            OriginPackage pkg = originPackages.get(i);
            sb.append("  {\n");
            sb.append("    \"origin\": \"").append(escapeJson(pkg.getOriginName())).append("\",\n");
            sb.append("    \"destinations\": [\n");

            List<Destination> dests = pkg.getDestinations();
            for (int j = 0; j < dests.size(); j++) {
                Destination d = dests.get(j);
                sb.append("      {\n");
                sb.append("        \"cityName\": \"").append(escapeJson(d.getCityName())).append("\",\n");
                sb.append("        \"priceAdult\": ").append(d.getPriceAdult()).append(",\n");
                sb.append("        \"priceChild\": ").append(d.getPriceChild()).append(",\n");
                sb.append("        \"description\": \"").append(escapeJson(d.getDescription())).append("\",\n");
                sb.append("        \"images\": [\n");

                List<String> imgs = d.getImages();
                for (int k = 0; k < imgs.size(); k++) {
                    sb.append("          \"").append(escapeJson(imgs.get(k))).append("\"");
                    if (k < imgs.size() - 1) {
                        sb.append(",");
                    }
                    sb.append("\n");
                }

                sb.append("        ]\n");
                sb.append("      }");
                if (j < dests.size() - 1) {
                    sb.append(",");
                }
                sb.append("\n");
            }

            sb.append("    ]\n");
            sb.append("  }");
            if (i < originPackages.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }

        sb.append("]\n");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(configFile))) {
            writer.write(sb.toString());
            return true;
        } catch (IOException e) {
            System.err.println("Gagal menyimpan file konfigurasi: " + e.getMessage());
            return false;
        }
    }

    // --- Private Helper Parser (Pure Java String & Regex Parsing) ---

    private List<String> parseTopLevelJsonObjects(String json) {
        List<String> result = new ArrayList<>();
        int depth = 0;
        int start = -1;
        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);
            if (c == '{') {
                if (depth == 0) {
                    start = i;
                }
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0 && start != -1) {
                    result.add(json.substring(start, i + 1));
                    start = -1;
                }
            }
        }
        return result;
    }

    private List<Destination> parseDestinationsFromObject(String objectStr) {
        List<Destination> destinations = new ArrayList<>();
        int destIndex = objectStr.indexOf("\"destinations\"");
        String destPart = (destIndex != -1) ? objectStr.substring(destIndex) : objectStr;

        int depth = 0;
        int start = -1;
        for (int i = 0; i < destPart.length(); i++) {
            char c = destPart.charAt(i);
            if (c == '{') {
                if (depth == 0) {
                    start = i;
                }
                depth++;
            } else if (c == '}') {
                depth--;
                if (depth == 0 && start != -1) {
                    String destObjStr = destPart.substring(start, i + 1);
                    String cityName = extractStringValue(destObjStr, "cityName");
                    int priceAdult = extractIntValue(destObjStr, "priceAdult");
                    int priceChild = extractIntValue(destObjStr, "priceChild");
                    String description = extractStringValue(destObjStr, "description");
                    List<String> images = extractArrayValues(destObjStr, "images");

                    if (cityName != null && !cityName.isEmpty()) {
                        destinations.add(new Destination(cityName, priceAdult, priceChild, description, images));
                    }
                    start = -1;
                }
            }
        }
        return destinations;
    }

    private String extractStringValue(String jsonObject, String key) {
        Pattern p = Pattern.compile("\"" + key + "\"\\s*:\\s*\"([^\"]+)\"");
        Matcher m = p.matcher(jsonObject);
        return m.find() ? m.group(1) : "";
    }

    private int extractIntValue(String jsonObject, String key) {
        Pattern p = Pattern.compile("\"" + key + "\"\\s*:\\s*(\\d+)");
        Matcher m = p.matcher(jsonObject);
        return m.find() ? Integer.parseInt(m.group(1)) : 0;
    }

    private List<String> extractArrayValues(String jsonObject, String key) {
        List<String> list = new ArrayList<>();
        Pattern arrayPattern = Pattern.compile("\"" + key + "\"\\s*:\\s*\\[([^\\]]*)\\]", Pattern.DOTALL);
        Matcher arrayMatcher = arrayPattern.matcher(jsonObject);

        if (arrayMatcher.find()) {
            String arrayContent = arrayMatcher.group(1);
            Pattern stringPattern = Pattern.compile("\"([^\"]+)\"");
            Matcher stringMatcher = stringPattern.matcher(arrayContent);
            while (stringMatcher.find()) {
                list.add(stringMatcher.group(1));
            }
        }
        return list;
    }

    private String escapeJson(String input) {
        if (input == null) return "";
        return input.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    /**
     * Resolving lokasi file secara dinamis agar kompatibel saat dijalankan dari IDE,
     * sub-folder workspace, maupun terminal command line.
     */
    public static File resolveFile(String relativePath) {
        File file1 = new File(System.getProperty("user.dir"), relativePath);
        if (file1.exists()) return file1;

        File file2 = new File(System.getProperty("user.dir"), "uas-pbo-unsia/" + relativePath);
        if (file2.exists()) return file2;

        try {
            File codeDir = new File(ConfigHandler.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            File parentDir = codeDir.isDirectory() ? codeDir : codeDir.getParentFile();

            File file3 = new File(parentDir, relativePath);
            if (file3.exists()) return file3;

            File file4 = new File(parentDir.getParentFile(), relativePath);
            if (file4.exists()) return file4;
        } catch (Exception ignored) {}

        return file1;
    }
}
```

### Maksud dan Tujuan Kode
* **Maksud**: Kelas `ConfigHandler` bertugas mengelola berkas konfigurasi eksternal format JSON (`destinations.json`). Kelas ini ditulis secara murni (Pure Java) tanpa mengandalkan pustaka pembantu eksternal (seperti Jackson, Gson, atau org.json) untuk meminimalkan ketergantungan *library* tambahan.
* **Tujuan**: Menerapkan algoritma parsing JSON secara mandiri. Kelas ini mendukung struktur JSON multi-keberangkatan (*multiple origin*) dengan melacak tanda kurung kurawal `{}` untuk mendeteksi kedalaman level objek JSON (*depth bracket tracking*). Kelas ini juga mengimplementasikan pencari berkas cerdas (`resolveFile`) untuk mendeteksi lokasi `destinations.json` secara dinamis terlepas dari lingkungan pengeksekusian aplikasi (baik IDE Eclipse/NetBeans/VSCode maupun lewat Command Line).

### Analisa Per Baris
* **Baris 1-6**: Mengimpor pustaka dasar I/O Java (`BufferedReader`, `BufferedWriter`, `File`, `FileReader`, `FileWriter`, `IOException`).
* **Baris 7-8**: Mengimpor koleksi list Java (`ArrayList`, `List`).
* **Baris 9-10**: Mengimpor pustaka Ekspresi Reguler (Regex) Java (`Matcher`, `Pattern`) untuk memparsing nilai JSON.
* **Baris 26**: `public static class OriginPackage {` — Mendeklarasikan inner class statis penyimpan paket data wisata per asal kota keberangkatan.
* **Baris 27**: `private String originName;` — Atribut privat nama kota keberangkatan asal (contoh: Jakarta).
* **Baris 28**: `private List<Destination> destinations;` — Koleksi destinasi tujuan wisata dari asal keberangkatan terkait.
* **Baris 30-33**: Konstruktor `OriginPackage` yang memiliki perlindungan *null list pointer*.
* **Baris 35-45**: Kumpulan getter dan setter untuk atribut di kelas `OriginPackage`.
* **Baris 48**: `private File configFile;` — Menampung referensi objek berkas konfigurasi JSON.
* **Baris 49**: `private List<OriginPackage> originPackages = new ArrayList<>();` — Menyimpan daftar seluruh origin package yang terurai dari JSON.
* **Baris 50**: `private String selectedOrigin = "Jakarta";` — Menampung kota asal yang dipilih secara aktif, default awal `"Jakarta"`.
* **Baris 57**: `public ConfigHandler(String fileName) {` — Konstruktor kelas `ConfigHandler`.
* **Baris 58**: `this.configFile = resolveFile(fileName);` — Menentukan lokasi file konfigurasi menggunakan algoritma pencari cerdas `resolveFile`.
* **Baris 61-81**: Kumpulan getter dan setter di kelas `ConfigHandler`.
* **Baris 86-92**: `public List<String> getOrigins() { ... }` — Mengekstrak seluruh nama kota origin yang ada dan mengembalikannya dalam bentuk list string untuk digunakan di dropdown `JComboBox` pada GUI.
* **Baris 100-110**: `public List<Destination> getDestinationsForOrigin(String originName) { ... }` — Mengembalikan daftar destinasi yang valid untuk kota asal terpilih.
* **Baris 117**: `public List<Destination> loadDestinations() {` — Metode utama untuk membaca file JSON dan mengurainya.
* **Baris 118**: `originPackages.clear();` — Mengosongkan data lama di memori sebelum memuat data baru.
* **Baris 120-123**: Cek validasi keberadaan file konfigurasi.
* **Baris 125-134**: Membaca file konfigurasi JSON baris demi baris lalu menggabungkannya ke dalam `StringBuilder`.
* **Baris 136**: `String json = content.toString().trim();` — Mengubah data ke string dan membuang spasi di awal/akhir.
* **Baris 139**: `if (json.startsWith("[")) {` — Mengecek jika root JSON berbentuk Array.
* **Baris 140-152**: Jika root berupa Array, urai setiap blok objek teratas (Origin), ambil properti `origin` dan daftar destinasinya, lalu tambahkan ke `originPackages`.
* **Baris 153-163**: Jika root berupa objek tunggal, langsung parse data single origin tersebut.
* **Baris 165-170**: Mengatur default origin terpilih ke elemen pertama hasil pembacaan JSON.
* **Baris 179**: `public boolean saveDestinations(List<Destination> destinations) {` — Metode penulisan balik data dari memori RAM ke file JSON.
* **Baris 180-231**: Menyusun kembali string dengan sintaksis JSON standar yang rapi, melakukan iterasi atas properti kota asal, nama tujuan, harga tiket dewasa/anak, deskripsi, dan daftar gambar.
* **Baris 233-239**: Menuliskan string JSON yang dirakit ke file konfigurasi eksternal menggunakan `BufferedWriter`.
* **Baris 244-264**: `private List<String> parseTopLevelJsonObjects(String json) {` — Algoritma manual pelacak kedalaman kurung kurawal (`depth`). Setiap kali program menemukan `{`, counter `depth` bertambah 1. Saat menemukan `}`, `depth` berkurang 1. Bila `depth` kembali ke 0, blok objek JSON tingkat atas telah berhasil dipisahkan dan dimasukkan ke dalam daftar hasil.
* **Baris 266-298**: `private List<Destination> parseDestinationsFromObject(String objectStr) {` — Menggunakan pelacak kurung kurawal untuk memisahkan setiap objek destinasi yang berada di dalam array `"destinations"`, mengurai atributnya satu per satu, dan memasukkannya ke dalam list model `Destination`.
* **Baris 300-304**: `extractStringValue(...)` — Fungsi berbasis pencocokan regex untuk mengambil nilai string dari suatu kunci di JSON.
* **Baris 306-310**: `extractIntValue(...)` — Fungsi regex untuk mengambil nilai integer (angka tarif).
* **Baris 312-326**: `extractArrayValues(...)` — Fungsi regex untuk mengurai data array bertipe string (seperti daftar jalur gambar).
* **Baris 328-331**: `escapeJson(...)` — Mengamankan karakter tanda kutip ganda dan backslash agar tidak merusak format berkas JSON ketika ditulis kembali ke disk.
* **Baris 337**: `public static File resolveFile(String relativePath) {` — Fungsi statis pencari lokasi file.
* **Baris 338-342**: Cek pertama di direktori kerja aktif (`user.dir`), dan cek kedua di dalam sub-folder `uas-pbo-unsia/`.
* **Baris 344-353**: Cek ketiga dan keempat dengan menelusuri lokasi perlindungan kode biner kelas (`CodeSource`) untuk melacak letak file relatif terhadap tempat eksekusi JAR/class.

---

<div style="page-break-after: always;"></div>

## 5. Kelas App (`App.java`)

### Kode Sumber
```java
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class App extends JFrame {

    // --- Modern Design System Tokens (Tailwind Slate / Modern Emerald Theme) ---
    private static final Color COLOR_MAIN_BG = new Color(248, 250, 252); // #F8FAFC
    private static final Color COLOR_CARD_BG = new Color(255, 255, 255); // #FFFFFF
    private static final Color COLOR_CARD_BORDER = new Color(226, 232, 240); // #E2E8F0
    private static final Color COLOR_INPUT_BORDER = new Color(148, 163, 184); // #94A3B8 (Slate 400 - Tegas & Jelas)
    private static final Color COLOR_HEADER_BG = new Color(15, 23, 42); // #0F172A (Slate 900)
    private static final Color COLOR_TEXT_MAIN = new Color(30, 41, 59); // #1E293B (Slate 800)
    private static final Color COLOR_TEXT_MUTED = new Color(100, 116, 139); // #64748B (Slate 500)
    private static final Color COLOR_EMERALD = new Color(16, 185, 129); // #10B981 (Emerald Green)
    private static final Color COLOR_PRICE_RED = new Color(225, 29, 72); // #E11D48

    private static final Font FONT_HEADER_TITLE = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font FONT_SECTION = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_LABEL = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_LABEL_BOLD = new Font("Segoe UI", Font.BOLD, 13);

    // Penangan File & Konfigurasi
    private ConfigHandler configHandler;
    private FileHandler fileHandler;

    private List<Destination> destinations;
    private Destination selectedDestination;

    // Component Form Kiri & Header
    private JComboBox<String> comboOrigin;
    private JTextField txtNama;
    private JPanel panelRadioKota;
    private ButtonGroup bgKota;
    private JLabel lblDeskripsiWisata;
    private JSpinner spinDewasa;
    private JSpinner spinAnak;
    private JSpinner spinDurasi;

    // Component Panel Kanan (Slideshow & Preview)
    private JPanel slideshowPanel;
    private TitledBorder slideshowBorder;
    private JLabel lblImageContainer;
    private Timer slideshowTimer;
    private int currentImageIndex = 0;

    // Component Informasi Harga & Output
    private JLabel lblHargaDewasa;
    private JLabel lblHargaAnak;
    private JLabel lblDurasiInfo;
    private JLabel lblSubtotal;
    private JLabel lblDiskon;
    private JLabel lblTotalBayar;

    // Tombol Aksi Bawah
    private JButton btnProses;
    private JButton btnReset;
    private JButton btnLihatLog;

    public App() {
        // Inisialisasi Handler File menggunakan Smart Locator
        configHandler = new ConfigHandler("destinations.json");
        fileHandler = new FileHandler(configHandler.getBaseDir(), "transaksi.txt");

        // Memuat Data Konfigurasi JSON (Array Multiple Origin & Destinasi)
        destinations = configHandler.loadDestinations();

        // Set Up Look and Feel (System Look and Feel)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("ComboBox.focus", new Color(0, 0, 0, 0));
            UIManager.put("RadioButton.focus", new Color(0, 0, 0, 0));
            UIManager.put("Button.focus", new Color(0, 0, 0, 0));
        } catch (Exception ignored) {
        }

        // Pengaturan Window Utama (Fixed Maximized)
        setTitle("Plesiran Yuk! Tiket Mudah, Liburan Meriah.");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(false);

        // Layout Utama
        JPanel contentPane = new JPanel(new BorderLayout(14, 14));
        contentPane.setBackground(COLOR_MAIN_BG);
        contentPane.setBorder(new EmptyBorder(16, 16, 16, 16));
        setContentPane(contentPane);

        // 1. Header Banner
        contentPane.add(createHeaderPanel(), BorderLayout.NORTH);

        // 2. Center Panel (Split Kiri Input, Kanan Preview/Harga)
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        centerPanel.setOpaque(false);
        centerPanel.add(createFormInputPanel());
        centerPanel.add(createPreviewHargaPanel());
        contentPane.add(centerPanel, BorderLayout.CENTER);

        // 3. Bottom Action Buttons Panel
        contentPane.add(createBottomActionPanel(), BorderLayout.SOUTH);

        // 4. Inisialisasi Timer Slideshow Otomatis (4 detik)
        slideshowTimer = new Timer(4000, e -> nextImage());
        slideshowTimer.start();

        // 5. Pilih Destinasi Pertama secara Default
        if (!destinations.isEmpty()) {
            updateSelectedDestination(destinations.get(0));
        } else {
            JOptionPane.showMessageDialog(this,
                    "Peringatan: Data destinasi tidak dapat dimuat!\nLokasi file yang dicari: "
                            + configHandler.getConfigFile().getAbsolutePath(),
                    "Gagal Memuat Konfigurasi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 5));
        panel.setBackground(COLOR_HEADER_BG);
        panel.setBorder(new EmptyBorder(14, 22, 14, 22));

        JLabel lblTitle = new JLabel("PLESIRAN YUK!");
        lblTitle.setFont(FONT_HEADER_TITLE);
        lblTitle.setForeground(Color.WHITE);

        JLabel lblSubTitle = new JLabel("Tiket Mudah, Liburan Meriah.");
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubTitle.setForeground(new Color(203, 213, 225));

        panel.add(lblTitle, BorderLayout.WEST);
        panel.add(lblSubTitle, BorderLayout.EAST);
        return panel;
    }

    private void onOriginChanged(String newOrigin) {
        configHandler.setOrigin(newOrigin);
        destinations = configHandler.getDestinationsForOrigin(newOrigin);
        rebuildDestinationRadioButtons();
    }

    private JPanel createCardPanel(String sectionTitle) {
        JPanel card = new JPanel(new BorderLayout(0, 10));
        card.setBackground(COLOR_CARD_BG);
        card.setBorder(new CompoundBorder(
                new LineBorder(COLOR_CARD_BORDER, 1, true),
                new EmptyBorder(14, 16, 14, 16)));

        if (sectionTitle != null && !sectionTitle.isEmpty()) {
            JLabel lblHeader = new JLabel(sectionTitle);
            lblHeader.setFont(FONT_SECTION);
            lblHeader.setForeground(COLOR_HEADER_BG);
            lblHeader.setBorder(new EmptyBorder(0, 0, 8, 0));
            card.add(lblHeader, BorderLayout.NORTH);
        }

        return card;
    }

    private JPanel createFormInputPanel() {
        JPanel card = createCardPanel("FORM PEMESANAN TIKET");

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        // Keberangkatan (Dropdown Multiple Origin)
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.35;
        JLabel lblOrigin = new JLabel("Keberangkatan:");
        lblOrigin.setFont(FONT_LABEL_BOLD);
        lblOrigin.setForeground(COLOR_TEXT_MAIN);
        formPanel.add(lblOrigin, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.65;
        comboOrigin = new JComboBox<>();
        List<String> origins = configHandler.getOrigins();
        for (String o : origins) {
            comboOrigin.addItem(o);
        }
        if (comboOrigin.getItemCount() > 0) {
            comboOrigin.setSelectedItem(configHandler.getOrigin());
        }
        comboOrigin.setFont(FONT_LABEL_BOLD);
        comboOrigin.setBackground(Color.WHITE);
        comboOrigin.setForeground(COLOR_TEXT_MAIN);
        comboOrigin.setFocusable(false);
        comboOrigin.setBorder(
                new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(4, 6, 4, 6)));

        comboOrigin.addActionListener(e -> {
            String selectedOrig = (String) comboOrigin.getSelectedItem();
            if (selectedOrig != null) {
                onOriginChanged(selectedOrig);
            }
        });
        formPanel.add(comboOrigin, gbc);

        // Data Pemesan (Nama)
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.35;
        JLabel lblNama = new JLabel("Nama Pemesan:");
        lblNama.setFont(FONT_LABEL_BOLD);
        lblNama.setForeground(COLOR_TEXT_MAIN);
        formPanel.add(lblNama, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.65;
        txtNama = new JTextField();
        txtNama.setFont(FONT_LABEL);
        txtNama.setBorder(new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(6, 8, 6, 8)));
        formPanel.add(txtNama, gbc);

        // Pilih Kota Destinasi
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        panelRadioKota = new JPanel(new GridLayout(0, 2, 8, 8));
        panelRadioKota.setOpaque(false);
        panelRadioKota.setBorder(new CompoundBorder(
                BorderFactory.createTitledBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true),
                        "Pilih Kota Tujuan Wisata",
                        TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN),
                new EmptyBorder(6, 8, 6, 8)));

        rebuildDestinationRadioButtons();
        formPanel.add(panelRadioKota, gbc);

        // Deskripsi Singkat Paket Wisata
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        lblDeskripsiWisata = new JLabel("", SwingConstants.LEFT);
        lblDeskripsiWisata.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDeskripsiWisata.setForeground(new Color(3, 105, 161));
        lblDeskripsiWisata.setBackground(new Color(240, 249, 255));
        lblDeskripsiWisata.setOpaque(true);
        lblDeskripsiWisata.setBorder(new CompoundBorder(
                new LineBorder(new Color(186, 230, 253), 1, true),
                new EmptyBorder(8, 10, 8, 10)));
        formPanel.add(lblDeskripsiWisata, gbc);

        // Detail Pemesanan Tiket
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JPanel panelTiket = new JPanel(new GridLayout(3, 2, 10, 8));
        panelTiket.setOpaque(false);
        panelTiket.setBorder(new CompoundBorder(
                BorderFactory.createTitledBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true),
                        "Jumlah Tiket & Durasi Wisata",
                        TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN),
                new EmptyBorder(6, 8, 6, 8)));

        spinDewasa = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        spinAnak = new JSpinner(new SpinnerNumberModel(0, 0, 100, 1));
        spinDurasi = new JSpinner(new SpinnerNumberModel(1, 1, 30, 1));

        spinDewasa.setBorder(new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(2, 4, 2, 4)));
        spinAnak.setBorder(new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(2, 4, 2, 4)));
        spinDurasi.setBorder(new CompoundBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true), new EmptyBorder(2, 4, 2, 4)));

        spinDewasa.setFont(FONT_LABEL_BOLD);
        spinAnak.setFont(FONT_LABEL_BOLD);
        spinDurasi.setFont(FONT_LABEL_BOLD);

        disableSpinnerKeyboardInput(spinDewasa);
        disableSpinnerKeyboardInput(spinAnak);
        disableSpinnerKeyboardInput(spinDurasi);

        JLabel lblDew = new JLabel("Tiket Dewasa:");
        lblDew.setFont(FONT_LABEL);
        panelTiket.add(lblDew);
        panelTiket.add(spinDewasa);

        JLabel lblAnk = new JLabel("Tiket Anak-anak:");
        lblAnk.setFont(FONT_LABEL);
        panelTiket.add(lblAnk);
        panelTiket.add(spinAnak);

        JLabel lblDur = new JLabel("Durasi Wisata (Hari):");
        lblDur.setFont(FONT_LABEL_BOLD);
        lblDur.setForeground(COLOR_TEXT_MAIN);
        panelTiket.add(lblDur);
        panelTiket.add(spinDurasi);

        formPanel.add(panelTiket, gbc);

        // Informasi Ketentuan Pemesanan
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        JPanel panelKetentuan = new JPanel(new GridLayout(0, 1, 8, 6));
        panelKetentuan.setOpaque(false);
        panelKetentuan.setBorder(new CompoundBorder(
                BorderFactory.createTitledBorder(new LineBorder(COLOR_INPUT_BORDER, 1, true),
                        "Ketentuan Pemesanan & Kebijakan Pembatalan Tiket",
                        TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN),
                new EmptyBorder(8, 10, 8, 10)));

        JLabel lblK1 = createInfoBadge("Nama pemesan wajib sesuai ID. Tiket anak berlaku untuk usia 2 - 11 tahun.");
        JLabel lblK2 = createInfoBadge("Diskon 10% (min Rp 5jt) & 15% (min Rp 15jt) terhitung otomatis saat pemesanan.");
        JLabel lblK3 = createInfoBadge("Gratis ubah tanggal wisata (reschedule) maksimal H-30 keberangkatan.");
        JLabel lblK4 = createInfoBadge("Kebijakan Refund: 75% (H-30), 50% (H-14), dan Non-refundable (H-7/Hari H).");

        panelKetentuan.add(lblK1);
        panelKetentuan.add(lblK2);
        panelKetentuan.add(lblK3);
        panelKetentuan.add(lblK4);

        formPanel.add(panelKetentuan, gbc);
        card.add(formPanel, BorderLayout.NORTH);
        return card;
    }

    private JLabel createInfoBadge(String text) {
        JLabel label = new JLabel("<html><font color='#334155'>" + text + "</font></html>");
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setBackground(new Color(241, 245, 249));
        label.setOpaque(true);
        label.setBorder(new CompoundBorder(
                new LineBorder(new Color(226, 232, 240), 1, true),
                new EmptyBorder(6, 10, 6, 10)));
        return label;
    }

    private void rebuildDestinationRadioButtons() {
        if (panelRadioKota == null) return;
        panelRadioKota.removeAll();
        bgKota = new ButtonGroup();

        for (Destination d : destinations) {
            JRadioButton rb = new JRadioButton(d.getCityName());
            rb.setFont(FONT_LABEL);
            rb.setOpaque(false);
            rb.setForeground(COLOR_TEXT_MAIN);
            rb.setFocusPainted(false);
            rb.addActionListener(e -> updateSelectedDestination(d));
            bgKota.add(rb);
            panelRadioKota.add(rb);

            if (destinations.indexOf(d) == 0) {
                rb.setSelected(true);
            }
        }
        panelRadioKota.revalidate();
        panelRadioKota.repaint();

        if (!destinations.isEmpty()) {
            updateSelectedDestination(destinations.get(0));
        } else {
            selectedDestination = null;
            if (lblDeskripsiWisata != null) lblDeskripsiWisata.setText("");
            if (lblImageContainer != null) lblImageContainer.setIcon(null);
            recalculateTotal();
        }
    }

    private void disableSpinnerKeyboardInput(JSpinner spinner) {
        spinner.addChangeListener(e -> recalculateTotal());
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JTextField textField = ((JSpinner.DefaultEditor) editor).getTextField();
            textField.setEditable(false);
            textField.setFocusable(false);
            textField.setBackground(Color.WHITE);
        }
    }

    private JPanel createPreviewHargaPanel() {
        JPanel card = createCardPanel("INFORMASI WISATA & HARGA");

        JPanel bodyPanel = new JPanel(new BorderLayout(0, 10));
        bodyPanel.setOpaque(false);

        // Sub-panel Slideshow
        slideshowPanel = new JPanel(new BorderLayout(6, 6));
        slideshowPanel.setOpaque(false);
        slideshowBorder = BorderFactory.createTitledBorder(new LineBorder(COLOR_CARD_BORDER, 1, true),
                "Galeri Wisata", TitledBorder.LEFT, TitledBorder.TOP, FONT_LABEL_BOLD, COLOR_TEXT_MAIN);
        slideshowPanel.setBorder(slideshowBorder);

        lblImageContainer = new JLabel("", SwingConstants.CENTER);
        lblImageContainer.setPreferredSize(new Dimension(600, 360));
        lblImageContainer.setBorder(new LineBorder(COLOR_CARD_BORDER, 1, true));
        lblImageContainer.setOpaque(true);
        lblImageContainer.setBackground(new Color(241, 245, 249));
        lblImageContainer.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                displayCurrentImage();
            }
        });
        slideshowPanel.add(lblImageContainer, BorderLayout.CENTER);
        bodyPanel.add(slideshowPanel, BorderLayout.NORTH);

        // Sub-panel Rincian Harga
        JPanel hargaPanel = new JPanel(new GridBagLayout());
        hargaPanel.setOpaque(false);
        hargaPanel.setBorder(new CompoundBorder(
                new LineBorder(COLOR_CARD_BORDER, 1, true),
                new EmptyBorder(10, 12, 10, 12)));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel lblHeaderHarga = new JLabel("Rincian Tarif & Pembayaran");
        lblHeaderHarga.setFont(FONT_LABEL_BOLD);
        lblHeaderHarga.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblHeaderHarga, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0.4;
        JLabel lblD = new JLabel("Tiket Dewasa:");
        lblD.setFont(FONT_LABEL);
        hargaPanel.add(lblD, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.6;
        lblHargaDewasa = new JLabel("0 Tiket (Rp 0 / org / hari)", SwingConstants.RIGHT);
        lblHargaDewasa.setFont(FONT_LABEL_BOLD);
        lblHargaDewasa.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblHargaDewasa, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.4;
        JLabel lblA = new JLabel("Tiket Anak-anak:");
        lblA.setFont(FONT_LABEL);
        hargaPanel.add(lblA, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.6;
        lblHargaAnak = new JLabel("Rp 0 / org / hari", SwingConstants.RIGHT);
        lblHargaAnak.setFont(FONT_LABEL_BOLD);
        lblHargaAnak.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblHargaAnak, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.4;
        JLabel lblDurTitle = new JLabel("Durasi Wisata:");
        lblDurTitle.setFont(FONT_LABEL);
        hargaPanel.add(lblDurTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 0.6;
        lblDurasiInfo = new JLabel("1 Hari", SwingConstants.RIGHT);
        lblDurasiInfo.setFont(FONT_LABEL_BOLD);
        lblDurasiInfo.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblDurasiInfo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.4;
        JLabel lblSubTitle = new JLabel("Subtotal:");
        lblSubTitle.setFont(FONT_LABEL);
        hargaPanel.add(lblSubTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 0.6;
        lblSubtotal = new JLabel("Rp 0", SwingConstants.RIGHT);
        lblSubtotal.setFont(FONT_LABEL_BOLD);
        lblSubtotal.setForeground(COLOR_TEXT_MAIN);
        hargaPanel.add(lblSubtotal, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.4;
        JLabel lblDiscTitle = new JLabel("Diskon Promo:");
        lblDiscTitle.setFont(FONT_LABEL);
        hargaPanel.add(lblDiscTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.weightx = 0.6;
        lblDiskon = new JLabel("Rp 0 (0%)", SwingConstants.RIGHT);
        lblDiskon.setFont(FONT_LABEL_BOLD);
        lblDiskon.setForeground(COLOR_TEXT_MUTED);
        hargaPanel.add(lblDiskon, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        hargaPanel.add(new JSeparator(), gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 1;
        JLabel lblTotalTitle = new JLabel("TOTAL BAYAR:");
        lblTotalTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTotalTitle.setForeground(COLOR_HEADER_BG);
        hargaPanel.add(lblTotalTitle, gbc);

        gbc.gridx = 1;
        gbc.gridy = 7;
        lblTotalBayar = new JLabel("Rp 0", SwingConstants.RIGHT);
        lblTotalBayar.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTotalBayar.setForeground(COLOR_PRICE_RED);
        hargaPanel.add(lblTotalBayar, gbc);

        bodyPanel.add(hargaPanel, BorderLayout.CENTER);
        card.add(bodyPanel, BorderLayout.NORTH);
        return card;
    }

    private JPanel createBottomActionPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
        panel.setOpaque(false);

        btnLihatLog = new ModernButton("Lihat Log Transaksi", new Color(241, 245, 249), COLOR_TEXT_MAIN);
        btnLihatLog.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLihatLog.addActionListener(e -> showLogDialog());

        btnReset = new ModernButton("Reset Form", new Color(241, 245, 249), COLOR_TEXT_MAIN);
        btnReset.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnReset.addActionListener(e -> resetForm());

        btnProses = new ModernButton("PROSES PEMESANAN", COLOR_EMERALD, Color.WHITE);
        btnProses.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnProses.setPreferredSize(new Dimension(220, 42));
        btnProses.addActionListener(e -> processBooking());

        panel.add(btnLihatLog);
        panel.add(btnReset);
        panel.add(btnProses);
        return panel;
    }

    private static class ModernButton extends JButton {
        private Color normalBg;
        private Color hoverBg;
        private Color pressBg;

        public ModernButton(String text, Color bg, Color fg) {
            super(text);
            this.normalBg = bg;
            this.hoverBg = bg.darker();
            this.pressBg = bg.darker().darker();
            setFont(new Font("Segoe UI", Font.BOLD, 12));
            setForeground(fg);
            setFocusPainted(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (getModel().isPressed()) {
                g2.setColor(pressBg);
            } else if (getModel().isRollover()) {
                g2.setColor(hoverBg);
            } else {
                g2.setColor(normalBg);
            }

            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
            g2.setColor(normalBg.darker());
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);

            FontMetrics fm = g2.getFontMetrics();
            Rectangle bounds = fm.getStringBounds(getText(), g2).getBounds();
            int x = (getWidth() - bounds.width) / 2;
            int y = (getHeight() - bounds.height) / 2 + fm.getAscent();

            g2.setColor(getForeground());
            g2.setFont(getFont());
            g2.drawString(getText(), x, y);
            g2.dispose();
        }
    }

    private void updateSelectedDestination(Destination d) {
        this.selectedDestination = d;
        this.currentImageIndex = 0;

        if (d != null) {
            if (lblHargaDewasa != null) lblHargaDewasa.setText(d.getFormattedPriceAdult() + " / org / hari");
            if (lblHargaAnak != null) lblHargaAnak.setText(d.getFormattedPriceChild() + " / org / hari");
            if (lblDeskripsiWisata != null) lblDeskripsiWisata.setText("<html><b>" + d.getDescription() + "</b></html>");
            if (slideshowBorder != null && slideshowPanel != null) {
                slideshowBorder.setTitle("Galeri Wisata " + d.getCityName());
                slideshowPanel.repaint();
            }
        }
        displayCurrentImage();
        recalculateTotal();
    }

    private void recalculateTotal() {
        if (selectedDestination == null) {
            if (lblSubtotal != null) lblSubtotal.setText("Rp 0");
            if (lblDiskon != null) lblDiskon.setText("Rp 0 (0%)");
            if (lblTotalBayar != null) lblTotalBayar.setText("Rp 0");
            return;
        }

        int qtyDewasa = (spinDewasa != null) ? (Integer) spinDewasa.getValue() : 0;
        int qtyAnak = (spinAnak != null) ? (Integer) spinAnak.getValue() : 0;
        int durasiHari = (spinDurasi != null) ? (Integer) spinDurasi.getValue() : 1;

        if (lblHargaDewasa != null) {
            lblHargaDewasa.setText(qtyDewasa + " Tiket (" + selectedDestination.getFormattedPriceAdult() + " / org / hari)");
        }
        if (lblHargaAnak != null) {
            lblHargaAnak.setText(qtyAnak + " Tiket (" + selectedDestination.getFormattedPriceChild() + " / org / hari)");
        }
        if (lblDurasiInfo != null) {
            lblDurasiInfo.setText(durasiHari + " Hari");
        }

        int subtotalPerHari = (qtyDewasa * selectedDestination.getPriceAdult()) + (qtyAnak * selectedDestination.getPriceChild());
        int subtotal = subtotalPerHari * durasiHari;

        int discPercent = 0;
        if (subtotal >= 15_000_000) {
            discPercent = 15;
        } else if (subtotal >= 5_000_000) {
            discPercent = 10;
        }

        int discAmount = (subtotal * discPercent) / 100;
        int totalBayar = subtotal - discAmount;

        if (lblSubtotal != null) lblSubtotal.setText(Destination.formatRupiah(subtotal));

        if (lblDiskon != null) {
            if (discPercent > 0) {
                lblDiskon.setText("- " + Destination.formatRupiah(discAmount) + " (" + discPercent + "%)");
                lblDiskon.setForeground(COLOR_EMERALD);
            } else {
                lblDiskon.setText("Rp 0 (0%)");
                lblDiskon.setForeground(COLOR_TEXT_MUTED);
            }
        }

        if (lblTotalBayar != null) lblTotalBayar.setText(Destination.formatRupiah(totalBayar));
    }

    private void displayCurrentImage() {
        if (selectedDestination == null || selectedDestination.getImages().isEmpty()) {
            if (lblImageContainer != null) {
                lblImageContainer.setIcon(null);
                lblImageContainer.setText("Tidak ada gambar");
            }
            return;
        }

        List<String> images = selectedDestination.getImages();
        if (currentImageIndex >= images.size()) currentImageIndex = 0;
        if (currentImageIndex < 0) currentImageIndex = images.size() - 1;

        String imgPath = images.get(currentImageIndex);
        File imgFile = new File(configHandler.getBaseDir(), imgPath);
        if (!imgFile.exists()) {
            imgFile = ConfigHandler.resolveFile(imgPath);
        }

        int targetW = (lblImageContainer != null && lblImageContainer.getWidth() > 0) ? lblImageContainer.getWidth() : 600;
        int targetH = (lblImageContainer != null && lblImageContainer.getHeight() > 0) ? lblImageContainer.getHeight() : 360;

        if (imgFile.exists()) {
            ImageIcon icon = new ImageIcon(imgFile.getAbsolutePath());
            Image img = getCoverScaledImage(icon.getImage(), targetW, targetH);
            if (lblImageContainer != null) {
                lblImageContainer.setIcon(new ImageIcon(img));
                lblImageContainer.setText("");
            }
        } else {
            if (lblImageContainer != null) {
                lblImageContainer.setIcon(null);
                lblImageContainer.setText("Gambar tidak ditemukan: " + imgPath);
            }
        }
    }

    private Image getCoverScaledImage(Image srcImg, int targetW, int targetH) {
        int imgW = srcImg.getWidth(null);
        int imgH = srcImg.getHeight(null);
        if (imgW <= 0 || imgH <= 0) return srcImg;

        double scaleW = (double) targetW / imgW;
        double scaleH = (double) targetH / imgH;
        double scale = Math.max(scaleW, scaleH);

        int newW = (int) Math.round(imgW * scale);
        int newH = (int) Math.round(imgH * scale);

        java.awt.image.BufferedImage output = new java.awt.image.BufferedImage(targetW, targetH, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = output.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int x = (targetW - newW) / 2;
        int y = (targetH - newH) / 2;

        g2.drawImage(srcImg, x, y, newW, newH, null);
        g2.dispose();
        return output;
    }

    private void nextImage() {
        if (selectedDestination == null) return;
        currentImageIndex++;
        displayCurrentImage();
    }

    private void processBooking() {
        String nama = txtNama.getText().trim();
        int qtyDewasa = (Integer) spinDewasa.getValue();
        int qtyAnak = (Integer) spinAnak.getValue();
        int durasiHari = (Integer) spinDurasi.getValue();
        String activeOrigin = configHandler.getOrigin();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Harap isi nama pemesan terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            txtNama.requestFocus();
            return;
        }
        if (qtyDewasa == 0 && qtyAnak == 0) {
            JOptionPane.showMessageDialog(this, "Pilih minimal 1 tiket (Dewasa atau Anak-anak)!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (selectedDestination == null) {
            JOptionPane.showMessageDialog(this, "Pilih kota tujuan terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Transaction transaction = new Transaction(activeOrigin, nama, selectedDestination, qtyDewasa, qtyAnak, durasiHari);
        boolean success = fileHandler.logTransaction(transaction);

        if (success) {
            JTextArea textArea = new JTextArea(transaction.toInvoiceString());
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            textArea.setEditable(false);

            JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Pemesanan Berhasil!", JOptionPane.INFORMATION_MESSAGE);
            resetForm();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal mencatat transaksi ke file log!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtNama.setText("");
        if (comboOrigin != null && comboOrigin.getItemCount() > 0) {
            comboOrigin.setSelectedIndex(0);
        }
        spinDewasa.setValue(0);
        spinAnak.setValue(0);
        spinDurasi.setValue(1);
        recalculateTotal();
        txtNama.requestFocus();
    }

    private void showLogDialog() {
        File logFile = fileHandler.getLogFile();
        String content = "";
        if (logFile.exists()) {
            try {
                content = Files.readString(logFile.toPath());
            } catch (Exception e) {
                content = "Gagal membaca log: " + e.getMessage();
            }
        } else {
            content = "Belum ada transaksi yang tercatat.";
        }

        JTextArea textArea = new JTextArea(content, 18, 45);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);

        JOptionPane.showMessageDialog(this, new JScrollPane(textArea), "Riwayat Log Transaksi (transaksi.txt)", JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new App().setVisible(true);
        });
    }
}
```

### Maksud dan Tujuan Kode
* **Maksud**: Kelas `App` merupakan kelas pengendali alur eksekusi program sekaligus pendesain antarmuka grafis (GUI) berbasis pustaka **Java Swing** dan **AWT**. Kelas ini menyajikan formulir transaksi dinamis, slideshow visual interaktif, kalkulator harga otomatis real-time, serta panel tombol aksi bawah.
* **Tujuan**: Menerapkan konsep antarmuka grafis yang ramah pengguna (*User-Friendly GUI*). Kelas ini menggunakan tata letak `GridBagLayout`, `GridLayout`, dan `BorderLayout` agar komponen visual tersusun rapi. Fitur slideshow otomatis menggunakan `javax.swing.Timer` yang berputar setiap 4 detik untuk mensimulasikan galeri foto pariwisata. Fungsi `getCoverScaledImage` menerapkan teknik penskalaan gambar dinamis berasaskan aspek rasio gambar agar menghasilkan visualisasi yang pas tanpa meregangkan proporsi gambar asli (mirip properti `object-fit: cover` pada halaman web CSS).

### Analisa Per Baris
* **Baris 1-5**: Mengimpor komponen Swing (`JFrame`, `Border`, `CompoundBorder`, `EmptyBorder`, `LineBorder`, `TitledBorder`) untuk mendesain jendela aplikasi dan garis tepi.
* **Baris 6**: `import java.awt.*;` — Mengimpor pustaka dasar Abstract Window Toolkit untuk mengelola tata letak, warna, grafis, dan fon teks.
* **Baris 7-9**: Mengimpor pustaka I/O file Java dan koleksi list.
* **Baris 16**: `public class App extends JFrame {` — Mendeklarasikan kelas `App` yang mewarisi sifat `JFrame` (Inheritance / Pewarisan) agar dapat berfungsi sebagai sebuah jendela program visual.
* **Baris 19-27**: Mendeklarasikan warna konstan bertema modern Slate dan Emerald, menyerupai skema warna framework CSS Tailwind.
* **Baris 29-32**: Mendeklarasikan objek fon bawaan menggunakan tipe font `"Segoe UI"` untuk estetika teks.
* **Baris 35-36**: Mendeklarasikan properti privat bertipe `ConfigHandler` dan `FileHandler` untuk pengelolaan data dan log berkas.
* **Baris 38-39**: Menampung referensi data seluruh destinasi dan destinasi yang sedang aktif dipilih.
* **Baris 42-69**: Mendeklarasikan komponen formulir seperti kombo boks, kolom teks, panel radio button, grup tombol, pemutar nilai angka (spinners), penampil gambar, timer, teks label, dan tombol aksi.
* **Baris 71**: `public App() {` — Konstruktor kelas `App` untuk inisialisasi aplikasi.
* **Baris 73**: `configHandler = new ConfigHandler("destinations.json");` — Instansiasi modul JSON handler dengan file target `destinations.json`.
* **Baris 74**: `fileHandler = new FileHandler(configHandler.getBaseDir(), "transaksi.txt");` — Instansiasi logger transaksi ke `transaksi.txt` di direktori yang sama dengan konfigurasi JSON.
* **Baris 77**: `destinations = configHandler.loadDestinations();` — Memanggil fungsi pembaca JSON untuk memuat data origin dan destinasi ke memori.
* **Baris 80-86**: Mengatur tema antarmuka visual agar menyesuaikan dengan tampilan sistem operasi (*System Look and Feel*) serta menonaktifkan garis fokus putus-putus pada tombol.
* **Baris 89**: `setTitle(...);` — Mengatur judul teks pada jendela program.
* **Baris 90**: `setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);` — Menutup dan mematikan proses di sistem operasi secara bersih saat tombol silang (x) ditekan.
* **Baris 91**: `setExtendedState(JFrame.MAXIMIZED_BOTH);` — Mengatur jendela terbuka secara layar penuh secara otomatis.
* **Baris 92**: `setResizable(false);` — Mengunci ukuran jendela agar tidak dapat diperkecil secara manual demi konsistensi tata letak.
* **Baris 95-98**: Membuat panel penampung utama `contentPane` dengan layout `BorderLayout` dan border kosong di tepinya.
* **Baris 101**: `contentPane.add(createHeaderPanel(), BorderLayout.NORTH);` — Meletakkan panel judul program di bagian atas jendela.
* **Baris 104-108**: Membuat panel tengah berbentuk grid dengan pembagian rata dua kolom (1 baris, 2 kolom) untuk memisahkan panel input formulir kiri dan panel preview harga kanan.
* **Baris 110**: `contentPane.add(createBottomActionPanel(), BorderLayout.SOUTH);` — Meletakkan panel tombol proses, reset, dan log transaksi di bagian bawah.
* **Baris 114**: `slideshowTimer = new Timer(4000, e -> nextImage());` — Membuat timer berdurasi 4 detik yang memicu pemutaran foto pariwisata berikutnya secara otomatis.
* **Baris 118-125**: Membuka program dengan destinasi indeks pertama sebagai default awal. Jika database kosong, berikan pop-up pesan peringatan kesalahan.
* **Baris 131**: `private JPanel createHeaderPanel() {` — Metode perakit panel judul atas bertema Slate 900 gelap dengan label judul dan slogan pariwisata.
* **Baris 152**: `private void onOriginChanged(String newOrigin) {` — Menangani pemicu ketika pilihan kota asal diubah. Program akan menyegarkan data destinasi dari JSON dan membangun ulang pilihan radio button.
* **Baris 161**: `private JPanel createCardPanel(String sectionTitle) {` — Metode pembuat kartu visual berwarna putih dengan bayangan garis pembatas untuk menampung formulir.
* **Baris 183**: `private JPanel createFormInputPanel() {` — Mendesain komponen formulir input.
* **Baris 205**: `comboOrigin = new JComboBox<>();` —Dropdown kota keberangkatan asal, isinya diisi dinamis dari data JSON melalui pemanggilan `configHandler.getOrigins()`.
* **Baris 220**: `comboOrigin.addActionListener(...)` — Event listener untuk mendeteksi penggantian pilihan dropdown kota keberangkatan.
* **Baris 240**: `txtNama = new JTextField();` — Area pengisian nama pelanggan.
* **Baris 249**: `panelRadioKota = new JPanel(new GridLayout(0, 2, 8, 8));` — Panel berlayout grid otomatis untuk menaruh pilihan kota tujuan sebagai radio button.
* **Baris 264**: `lblDeskripsiWisata = new JLabel("", SwingConstants.LEFT);` — Label penampil informasi ringkasan paket wisata dari destinasi aktif.
* **Baris 286-288**: `spinDewasa`, `spinAnak`, `spinDurasi` — Komponen pemilih angka untuk kuantitas tiket dewasa/anak dan durasi hari perjalanan.
* **Baris 302-304**: Menonaktifkan ketikan keyboard manual pada komponen spinner agar data yang masuk selalu tervalidasi sebagai angka (melalui tombol panah spinner).
* **Baris 328**: `JPanel panelKetentuan = new JPanel(new GridLayout(0, 1, 8, 6));` — Membuat panel khusus ketentuan pembelian tiket dan info pembatalan tiket.
* **Baris 357**: `private JLabel createInfoBadge(String text) {` — Penolong pembuatan badge teks berwarna abu-abu terang.
* **Baris 373**: `private void rebuildDestinationRadioButtons() {` — Metode untuk membersihkan dan membuat ulang daftar tombol radio tujuan pariwisata (Bandung, Yogyakarta, Bali, Lombok) ketika kota keberangkatan diubah.
* **Baris 380**: `JRadioButton rb = new JRadioButton(d.getCityName());` — Membuat radio button baru untuk destinasi terkait.
* **Baris 385**: `rb.addActionListener(e -> updateSelectedDestination(d));` — Ketika tombol radio kota diklik, perbarui informasi destinasi terpilih secara real-time.
* **Baris 408**: `private void disableSpinnerKeyboardInput(JSpinner spinner) {` — Mengunci editor input spinner agar hanya bisa diubah via tombol kontrol spinner dan memicu kalkulator harga otomatis setiap nilainya berubah.
* **Baris 428**: `private JPanel createPreviewHargaPanel() {` — Mendesain bagian penampil galeri pariwisata dan kalkulator harga di kolom kanan.
* **Baris 441**: `lblImageContainer = new JLabel("", SwingConstants.CENTER);` — Wadah penampil foto pariwisata.
* **Baris 446**: `lblImageContainer.addComponentListener(...)` — Mendeteksi perubahan ukuran visual wadah agar program menggambar ulang foto secara proporsional sesuai dengan resolusi layar monitor.
* **Baris 457**: `JPanel hargaPanel = new JPanel(new GridBagLayout());` — Panel rincian pembayaran kotor, diskon, dan total bersih tagihan.
* **Baris 574**: `lblTotalBayar = new JLabel("Rp 0", SwingConstants.RIGHT);` — Label penampil total bayar bersih dengan ukuran teks besar (22pt) berwarna Rose Red menyala agar mudah dibaca pengguna.
* **Baris 587**: `private JPanel createBottomActionPanel() {` — Metode untuk membuat panel tombol aksi di bagian pojok kanan bawah.
* **Baris 614**: `private static class ModernButton extends JButton {` — Inner class yang meng-override kelas `JButton` untuk merancang tombol visual modern tanpa border kaku standar Windows lama.
* **Baris 634**: `@Override protected void paintComponent(Graphics g) {` — Menggambar manual latar belakang tombol bulat (*rounded rectangle*) dengan efek warna gradasi saat disentuh kursor (*rollover*) atau ditekan (*pressed*).
* **Baris 666**: `private void updateSelectedDestination(Destination d) {` — Mengganti kota tujuan wisata yang aktif di sistem, memicu penggantian album foto pariwisata, dan memperbarui label deskripsi.
* **Baris 691**: `private void recalculateTotal() {` — Logika kalkulasi real-time. Fungsi ini mengambil kuantitas dari spinner dewasa, anak, dan durasi hari, mengalikannya dengan tarif destinasi aktif, menghitung persen diskon (10% / 15%), menghitung nominal potongan, dan menuliskan hasilnya ke label visual secara instan.
* **Baris 751**: `private void displayCurrentImage() {` — Fungsi membaca file foto dari folder `images/` sesuai indeks slideshow pariwisata yang aktif.
* **Baris 779**: `Image img = getCoverScaledImage(icon.getImage(), targetW, targetH);` — Menskalakan foto yang dibaca menggunakan algoritma cropping cover.
* **Baris 796**: `private Image getCoverScaledImage(Image srcImg, int targetW, int targetH) {` — Fungsi utilitas grafis. Program membandingkan rasio lebar dan tinggi gambar asli terhadap ukuran wadah, lalu mengambil faktor skala terbesar (`Math.max`).
* **Baris 809-810**: Membuat wadah biner bitmap baru `BufferedImage` berkualitas tinggi.
* **Baris 812-814**: Mengaktifkan rendering bilinear dan anti-aliasing agar hasil gambar yang diperkecil/diperbesar tetap tajam dan tidak pecah (jaggies).
* **Baris 816-819**: Menghitung titik koordinat sentral (tengah) agar gambar diposisikan presisi di tengah wadah sebelum digambar.
* **Baris 824**: `private void nextImage() {` — Menggeser indeks foto galeri pariwisata ke gambar berikutnya untuk animasi slideshow.
* **Baris 834**: `private void processBooking() {` — Menangani klik tombol "PROSES PEMESANAN".
* **Baris 842-859**: Validasi formulir: nama tidak boleh kosong, minimal harus memesan 1 buah tiket dewasa/anak.
* **Baris 862**: `Transaction transaction = new Transaction(...);` — Membuat objek transaksi baru.
* **Baris 866**: `boolean success = fileHandler.logTransaction(transaction);` — Memanggil FileHandler untuk merekam invoice ke `transaksi.txt`.
* **Baris 868-876**: Jika berhasil ditulis ke berkas, tampilkan pop-up dialog konfirmasi faktur pembelian menggunakan huruf lebar konstan (*monospaced font*), lalu kosongkan isian form untuk transaksi berikutnya.
* **Baris 886**: `private void resetForm() {` — Mengosongkan kolom input nama pemesan dan menyetel ulang spinner ke nilai default.
* **Baris 901**: `private void showLogDialog() {` — Membaca isi berkas `transaksi.txt` menggunakan pustaka `Files.readString` lalu menyajikannya di jendela pop-up gulir agar pengguna dapat memeriksa seluruh log transaksi terdahulu.
* **Baris 925**: `public static void main(String[] args) {` — Titik masuk eksekusi thread GUI Swing secara aman (*Event Dispatch Thread*).

---

### Hasil Menjalankan Program (Screenshot Referensi)

![Tampilan Utama Aplikasi Plesiran Yuk](images/screenshot_uas_main.png)
*(Catatan: Pastikan file `destinations.json` dan folder `images/` berada dalam direktori kerja yang sama untuk memuat data origin dan foto pariwisata dengan sempurna.)*

---
Dibuat oleh **Angga Alfiansah (240101010032)** untuk memenuhi persyaratan kelulusan mata kuliah **Pemrograman Berorientasi Objek (SI403)**.
