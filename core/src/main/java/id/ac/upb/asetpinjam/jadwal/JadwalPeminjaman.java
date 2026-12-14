
package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman lama : daftar) {
            boolean asetSama = lama.getAset().getKode()
                    .equals(baru.getAset().getKode());

            boolean waktuTumpangTindih =
                    baru.getMulai().isBefore(lama.getSelesai())
                    && lama.getMulai().isBefore(baru.getSelesai());

            if (asetSama && waktuTumpangTindih) {
                return true;
            }
        }

        return false;
    }

    public List<Peminjaman> semuaUrutMulai() {
        return daftar.stream()
                .sorted(Comparator.comparing(Peminjaman::getMulai))
                .collect(Collectors.toList());
    }

    public Map<String, List<Peminjaman>> perAset() {
        return daftar.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getAset().getKode()
                ));
    }

    public boolean hapus(String id) {
        return daftar.removeIf(
                p -> Objects.equals(p.getId(), id)
        );
    }

    /** Mengajukan peminjaman setelah pemeriksaan bentrok dan kuota. */
    public void ajukan(Peminjaman baru) {

        // Periksa bentrok terlebih dahulu.
        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(
                    baru.getAset().getKode()
            );
        }

        // Kuota hanya berlaku untuk laptop.
        if (baru.getAset().getJenis() == JenisAset.LAPTOP) {

            long jumlahLaptopAktif = daftar.stream()
                    .filter(p -> p.getPeminjam().id()
                            .equals(baru.getPeminjam().id()))
                    .filter(p -> p.getAset().getJenis()
                            == JenisAset.LAPTOP)
                    .filter(p ->
                            p.getStatus() == StatusPeminjaman.DISETUJUI
                            || p.getStatus() == StatusPeminjaman.DIPINJAM)
                    .count();

            if (jumlahLaptopAktif >= kuotaLaptop) {
                throw new KuotaHabisException(
                        baru.getPeminjam().id(),
                        kuotaLaptop
                );
            }
        }

        // Tambahkan hanya jika semua pemeriksaan lolos.
        daftar.add(baru);
    }
}
