# Minggu 9: Exception Handling

## Tujuan
Menerapkan exception khusus domain dan menjaga konsistensi objek ketika terjadi kegagalan.

## Implementasi
1. Membuat `PeminjamanBentrokException` untuk menangani jadwal peminjaman yang bertabrakan.
2. Membuat `KuotaHabisException` untuk menangani peminjaman laptop yang melebihi kuota.
3. Membuat `StatusTidakSahException` untuk menangani perubahan status yang tidak sesuai aturan.
4. Mengimplementasikan validasi transisi status pada `Peminjaman.ubahStatus()`.
5. Mengimplementasikan validasi bentrok jadwal dan kuota laptop pada `JadwalPeminjaman.ajukan()`.

## Keputusan
- Status `DIAJUKAN` tetap menempati jadwal, tetapi belum dihitung dalam kuota laptop.
- Status `DISETUJUI` dan `DIPINJAM` dihitung dalam kuota laptop.
- Status `DITOLAK` dan `DIBATALKAN` tidak menempati jadwal.
- Jika terjadi kegagalan, peminjaman baru tidak ditambahkan ke jadwal.

## Pengujian
Menjalankan perintah:

```powershell
.\scripts\uji.ps1 -Minggu 9
```

Hasil:
- Total tes: 52
- Berhasil: 52
- Gagal: 0
- Error: 0
- Skipped: 0
- Status: BUILD SUCCESS

## Bukti
Screenshot pengujian disimpan sebagai `pengujian minggu 09.png`.

## Penggunaan AI
Menggunakan ChatGPT untuk membantu memahami exception handling, menyusun implementasi exception khusus, memeriksa aturan perubahan status, dan membantu analisis hasil pengujian. Kode tetap diperiksa dan diuji secara mandiri.
