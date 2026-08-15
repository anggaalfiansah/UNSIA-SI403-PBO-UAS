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
