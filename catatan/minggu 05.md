# Minggu 5 — Abstraction

## Tujuan
Menerapkan konsep abstraction pada sistem Aset-Pinjam dengan menggunakan abstract class dan interface.

## Implementasi

### 1. Abstract Class Aset
- Mengubah `Aset` menjadi abstract class.
- Mengimplementasikan metode `bisaDipinjam()`.
- Aset hanya dapat dipinjam apabila statusnya `TERSEDIA` dan kondisinya bukan `RUSAK_BERAT`.
- Mengubah metode `hitungDenda(int hariTerlambat)` menjadi abstract agar setiap subclass memiliki implementasi sendiri.

### 2. DendaFlat
- Mengimplementasikan interface `AturanDenda`.
- Perhitungan denda menggunakan hasil dari `aset.hitungDenda(hariTerlambat)`.

### 3. DendaProgresif
- Mengimplementasikan interface `AturanDenda`.
- Menggunakan denda flat sebagai dasar perhitungan.
- Denda meningkat sebesar 5% untuk setiap hari setelah hari pertama.
- Keterlambatan 0 hari menghasilkan denda Rp0.
- Hasil perhitungan dibulatkan ke atas ke rupiah penuh.

## Pengujian

Perintah pengujian:

```powershell
.\scripts\uji.ps1 -Minggu 5
```

Hasil pengujian:
- Minggu 1: 5 tes berhasil.
- Minggu 2: 6 tes berhasil.
- Minggu 3: 8 tes berhasil.
- Minggu 4: 8 tes berhasil.
- Minggu 5: 5 tes berhasil.
- Total: 32 tes berhasil.
- Failures: 0.
- Errors: 0.
- Skipped: 0.
- Build: SUCCESS.

Kelas pengujian Minggu 5: `Minggu05AbstraksiTest`.

## Penggunaan AI
AI digunakan sebagai alat bantu untuk memahami konsep abstract class dan interface, membantu implementasi metode `bisaDipinjam()`, serta menyusun rumus denda progresif. Hasil implementasi diperiksa kembali melalui pengujian Maven.

## Kesimpulan
Pada Minggu 5, konsep abstraction berhasil diterapkan pada sistem Aset-Pinjam. Class `Aset` menjadi abstract class, sedangkan aturan denda diterapkan menggunakan interface `AturanDenda` melalui `DendaFlat` dan `DendaProgresif`. Seluruh 32 pengujian dari Minggu 1 sampai Minggu 5 berhasil dijalankan tanpa kegagalan.