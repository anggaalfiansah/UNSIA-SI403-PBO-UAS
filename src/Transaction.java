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
