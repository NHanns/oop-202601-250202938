package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 5: denda yang makin berat bila makin lama terlambat.
 * Denda naik 5% untuk setiap hari setelah hari pertama.
 */
public class DendaProgresif implements AturanDenda {

    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        if (hariTerlambat == 0) {
            return 0;
        }

        long dendaFlat = aset.hitungDenda(hariTerlambat);
        long persentase = 100 + (5L * (hariTerlambat - 1));

        return (dendaFlat * persentase + 99) / 100;
    }
}