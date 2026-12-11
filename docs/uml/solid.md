# Analisis Prinsip SOLID

## 1. Open/Closed Principle (OCP)

Prinsip Open/Closed Principle menjelaskan bahwa sebuah class harus terbuka untuk pengembangan, tetapi tertutup untuk perubahan.

Pada project Aset-Pinjam, prinsip ini terlihat pada interface `AturanDenda` yang memiliki method `hitung()`. Interface tersebut dapat diimplementasikan oleh beberapa class, seperti `DendaFlat` dan `DendaProgresif`.

Dengan demikian, jenis perhitungan denda baru dapat ditambahkan melalui implementasi baru tanpa harus mengubah interface `AturanDenda`.

## 2. Dependency Inversion Principle (DIP)

Prinsip Dependency Inversion Principle menjelaskan bahwa class tingkat tinggi sebaiknya bergantung pada abstraksi, bukan pada implementasi konkret.

Pada project Aset-Pinjam, prinsip ini terlihat pada class `JdbcPeminjamanDAO` yang menggunakan interface `AsetDAO` sebagai dependensi melalui constructor.

Dengan cara ini, `JdbcPeminjamanDAO` tidak harus bergantung langsung pada class konkret seperti `JdbcAsetDAO`, sehingga kode lebih fleksibel dan mudah dikembangkan.