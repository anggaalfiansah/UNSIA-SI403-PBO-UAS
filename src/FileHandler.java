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
