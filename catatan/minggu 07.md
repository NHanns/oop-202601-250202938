# Minggu 7 — Jadwal Peminjaman

## Tujuan
Mempelajari dan menerapkan pengelolaan jadwal peminjaman menggunakan Java Collection, Comparator, dan Map.

## Implementasi
Pada minggu ini saya menyelesaikan empat method pada class `JadwalPeminjaman`, yaitu:

1. **`bentrok(Peminjaman baru)`**  
   Memeriksa apakah jadwal peminjaman baru bertabrakan dengan peminjaman yang sudah ada pada aset yang sama.

2. **`semuaUrutMulai()`**  
   Mengembalikan seluruh daftar peminjaman yang sudah diurutkan berdasarkan waktu mulai secara menaik menggunakan Comparator.

3. **`perAset()`**  
   Mengelompokkan daftar peminjaman berdasarkan kode aset menggunakan Map.

4. **`hapus(String id)`**  
   Menghapus peminjaman berdasarkan ID dan mengembalikan nilai `true` jika data berhasil dihapus.

## Keputusan Desain
Jadwal peminjaman yang selesai tepat ketika jadwal berikutnya dimulai tidak dianggap bentrok.

Contoh:
- Peminjaman pertama: 09.00–11.00.
- Peminjaman kedua: 11.00–13.00.
- Hasil: Tidak bentrok.

Keputusan ini dibuat karena kedua peminjaman tidak menggunakan aset pada waktu yang bersamaan. Keputusan tersebut dicatat pada A-01 di `docs/asumsi.md`.

## Pengujian
Pengujian dilakukan menggunakan perintah:

`.\scripts\uji.ps1 -Minggu 7`

Hasil pengujian:
- Total pengujian: 43.
- Berhasil: 43.
- Gagal: 0.
- Error: 0.
- Skipped: 0.
- Status akhir: **BUILD SUCCESS**.

Seluruh pengujian dari Minggu 1 sampai Minggu 7 berhasil dijalankan.

## Kesimpulan
Pada minggu ini saya berhasil mengimplementasikan pengelolaan jadwal peminjaman menggunakan Java Collection. Saya juga memahami cara memeriksa bentrok waktu, mengurutkan data, mengelompokkan data berdasarkan kode aset, dan menghapus data berdasarkan ID.

## Bukti Tugas
Bukti pengujian berupa screenshot terminal yang menunjukkan hasil 43 pengujian berhasil dan status BUILD SUCCESS.

## Penggunaan AI
AI digunakan untuk membantu memahami logika program, memberikan arahan implementasi method pada `JadwalPeminjaman`, membantu memperbaiki kode, serta menyusun dokumentasi dan catatan tugas.