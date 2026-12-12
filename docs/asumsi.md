
# Asumsi dan Keputusan Desain

## Aturan ambigu dari docs/aturan-bisnis.md

### A-01: Batas waktu peminjaman yang berdekatan

- Pertanyaan: Peminjaman 09:00–11:00 dan 11:00–13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok jika waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya.
- Alasan: Kedua peminjaman tidak menggunakan aset pada waktu yang bersamaan.
- Dampak ke kode: Pemeriksaan bentrok pada metode `JadwalPeminjaman.bentrok()`.
- Tes yang membuktikan: `batasWaktuBerurutanTidakBentrok()`.

### A-02: Perhitungan keterlambatan sebagian hari

- Pertanyaan: Bagaimana denda dihitung bila terlambat 1 menit atau 25 jam?
- Keputusan: Setiap keterlambatan yang belum mencapai satu hari penuh tetap dihitung sebagai satu hari. Dengan demikian, keterlambatan 1 menit dihitung 1 hari dan 25 jam dihitung 2 hari.
- Alasan: Pembulatan ke atas lebih adil terhadap aturan keterlambatan dan menghindari keterlambatan sebagian hari dianggap gratis.
- Dampak ke kode: Konversi durasi keterlambatan menjadi jumlah hari sebelum memanggil metode `hitungDenda()`.
- Tes yang membuktikan: `keterlambatanSatuMenitDihitungSatuHari()` dan `keterlambatanDuaPuluhLimaJamDihitungDuaHari()`.

### A-03: Peminjaman aset yang sama dua kali dalam sehari

- Pertanyaan: Bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?
- Keputusan: Boleh selama rentang waktu kedua peminjaman tidak tumpang tindih dan seluruh aturan peminjaman terpenuhi.
- Alasan: Penggunaan aset pada waktu berbeda tidak menyebabkan bentrok selama aset tersedia pada masing-masing jadwal.
- Dampak ke kode: Validasi bentrok pada proses pengajuan peminjaman.
- Tes yang membuktikan: `peminjamBolehMeminjamAsetSamaDuaKaliJikaJadwalBerbeda()`.

### A-04: Tanggung jawab biaya ketika tidak ada saksi

- Pertanyaan: Siapa menanggung biaya bila kondisi aset saat kembali lebih buruk dan tidak ada saksi?
- Keputusan: Peminjam tidak langsung dibebankan biaya kerusakan apabila tidak ada bukti yang cukup untuk menentukan pihak yang bertanggung jawab. Petugas atau admin perlu melakukan pemeriksaan lebih lanjut.
- Alasan: Pembebanan biaya harus didasarkan pada bukti dan pemeriksaan, bukan dugaan.
- Dampak ke kode: Proses pemeriksaan kondisi aset saat pengembalian dan pencatatan hasil pemeriksaan.
- Tes yang membuktikan: `kerusakanTanpaBuktiTidakLangsungDibebankanKePeminjam()`.

### A-05: Aset rusak setelah pengajuan disetujui

- Pertanyaan: Apa yang terjadi pada pengajuan yang sudah disetujui bila aset dinyatakan rusak sebelum serah terima?
- Keputusan: Peminjaman dibatalkan dan statusnya berubah menjadi `DIBATALKAN`. Peminjam diberi informasi bahwa aset tidak dapat digunakan. Tidak dikenakan sanksi kepada peminjam.
- Alasan: Aset yang rusak berat tidak memenuhi syarat untuk dipinjam, meskipun pengajuannya sudah disetujui.
- Dampak ke kode: Validasi kondisi aset sebelum serah terima dan perpindahan status peminjaman.
- Tes yang membuktikan: `asetRusakSebelumSerahTerimaMembatalkanPeminjaman()`.

### A-06: Pembatalan mendadak dan pembatalan pengajuan

- Pertanyaan: Apakah pembatalan mendadak kurang dari 1 jam sebelum mulai dikenai sanksi? Bolehkah status `DIAJUKAN` langsung berubah menjadi `DIBATALKAN`?
- Keputusan: Pembatalan kurang dari 1 jam sebelum waktu mulai tidak dikenakan denda uang, tetapi dapat dicatat sebagai riwayat pembatalan. Status `DIAJUKAN` tidak boleh langsung berubah menjadi `DIBATALKAN` karena perpindahan tersebut tidak tercantum dalam aturan perpindahan status. Pengajuan yang belum disetujui harus diproses sesuai alur status yang tersedia.
- Alasan: Perpindahan status harus konsisten dengan aturan bisnis yang sudah ditentukan. Sanksi uang juga tidak diterapkan tanpa ketentuan tarif yang jelas.
- Dampak ke kode: Validasi perpindahan status peminjaman dan pencatatan pembatalan.
- Tes yang membuktikan: `pembatalanKurangDariSatuJamTidakDikenakanDendaUang()` dan `pengajuanTidakBolehLangsungBerubahMenjadiDibatalkan()`.

### A-07: Pengaruh status terhadap jadwal dan kuota

- Pertanyaan: Apakah peminjaman berstatus `DITOLAK` atau `DIBATALKAN` masih menempati jadwal? Apakah `DIAJUKAN` dihitung dalam kuota?
- Keputusan: Peminjaman berstatus `DITOLAK` dan `DIBATALKAN` tidak lagi menempati jadwal. Pengajuan berstatus `DIAJUKAN` tetap diperhitungkan dalam pemeriksaan bentrok jadwal agar tidak terjadi pengajuan yang saling bertabrakan. Namun, `DIAJUKAN` tidak dihitung dalam kuota laptop karena aturan kuota hanya berlaku untuk status `DISETUJUI` dan `DIPINJAM`.
- Alasan: Jadwal perlu terlindungi selama pengajuan masih menunggu keputusan, sedangkan perhitungan kuota harus mengikuti aturan pasti dalam dokumen.
- Dampak ke kode: Validasi bentrok jadwal dan validasi kuota laptop.
- Tes yang membuktikan: `statusDitolakTidakMenempatiJadwal()`, `statusDibatalkanTidakMenempatiJadwal()`, dan `statusDiajukanTidakDihitungDalamKuotaLaptop()`.

## Asumsi lain

### A-08: Rumus denda progresif

- Pertanyaan: Bagaimana menentukan kenaikan denda agar semakin besar ketika jumlah hari keterlambatan bertambah?
- Keputusan: Menggunakan denda flat sebagai dasar, kemudian menaikkan persentase sebesar 5% untuk setiap hari setelah hari pertama. Hari ke-1 dikenakan 100% denda flat, hari ke-2 sebesar 105%, hari ke-3 sebesar 110%, dan seterusnya. Keterlambatan 0 hari dikenakan denda Rp0. Hasil perhitungan dibulatkan ke atas ke rupiah terdekat.
- Alasan: Denda progresif memberikan konsekuensi yang meningkat seiring bertambahnya hari keterlambatan, tetapi tetap menggunakan denda flat sebagai dasar perhitungan.
- Dampak ke kode: Implementasi perhitungan pada `DendaProgresif.hitung()`.
- Tes yang membuktikan: Pengujian denda progresif pada `Minggu05AbstraksiTest`.
