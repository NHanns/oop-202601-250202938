# Minggu 06 – UML dan SOLID

## Tujuan Pembelajaran

Memahami penggunaan UML untuk menggambarkan struktur dan alur interaksi dalam sistem serta memahami penerapan prinsip SOLID pada pemrograman berorientasi objek.

## Hasil Pengerjaan

1. Membuat Class Diagram pada `docs/uml/class.mmd` untuk menggambarkan struktur class, atribut, method, dan hubungan antarkelas pada project Aset-Pinjam.
2. Membuat Sequence Diagram pada `docs/uml/sequence.mmd` untuk menggambarkan alur pengajuan peminjaman, termasuk kondisi berhasil dan konflik jadwal.
3. Membuat analisis prinsip SOLID pada `docs/uml/solid.md`.
4. Menganalisis penerapan Open/Closed Principle (OCP) dan Dependency Inversion Principle (DIP) pada kode project.

## Penerapan SOLID

- **Open/Closed Principle (OCP):** Interface `AturanDenda` dapat memiliki beberapa implementasi, seperti `DendaFlat` dan `DendaProgresif`, sehingga jenis perhitungan denda baru dapat ditambahkan tanpa mengubah interface.
- **Dependency Inversion Principle (DIP):** Class `JdbcPeminjamanDAO` menggunakan interface `AsetDAO` sebagai dependensi melalui constructor, bukan bergantung langsung pada implementasi konkret.

## Pengujian

Menjalankan perintah:

```powershell
.\scripts\uji.ps1 -Minggu 6
```

Hasil pengujian:
- Total tes: 35
- Failures: 0
- Errors: 0
- Skipped: 0
- `Minggu06DokumenTest`: 3 tes berhasil.
- Build: SUCCESS.

## Kendala

Tidak ada kendala besar selama pengerjaan. Diagram UML dibuat menggunakan Mermaid dan dokumentasi prinsip SOLID ditulis dalam Markdown.

## Penggunaan AI

Menggunakan ChatGPT sebagai alat bantu untuk memahami pembuatan Class Diagram dan Sequence Diagram menggunakan Mermaid, menganalisis penerapan prinsip SOLID berdasarkan struktur kode project, serta membantu menyusun dokumentasi. Seluruh hasil disesuaikan dengan struktur project Aset-Pinjam.

## Kesimpulan

Pada minggu keenam, berhasil dibuat dokumentasi UML berupa Class Diagram dan Sequence Diagram serta analisis dua prinsip SOLID, yaitu OCP dan DIP. Pengujian minggu keenam berhasil dijalankan dengan hasil BUILD SUCCESS dan tanpa kegagalan tes.