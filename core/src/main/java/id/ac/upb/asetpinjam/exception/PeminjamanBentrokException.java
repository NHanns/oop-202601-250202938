
package id.ac.upb.asetpinjam.exception;

/** Exception ketika jadwal peminjaman aset bentrok. */
public class PeminjamanBentrokException extends AsetPinjamException {

    public PeminjamanBentrokException(String kodeAset) {
        super("Peminjaman bentrok dengan jadwal lain untuk aset: " + kodeAset);
    }
}
