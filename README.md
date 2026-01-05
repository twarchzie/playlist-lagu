# Playlist Lagu (Linked List)

## Penjelasan Program
Aplikasi ini dibuat menggunakan bahasa pemrograman Java untuk menerapkan konsep struktur data Linked List. Program ini bekerja dengan cara menyimpan lagu sebagai objek yang saling terhubung, membentuk sebuah playlist yang dapat ditampilkan secara berurutan. Setiap lagu disusun sebagai satu simpul (node) dan memiliki hubungan ke lagu berikutnya, sehingga data dapat ditelusuri dari awal sampai akhir playlist.

--------------------------------------------------------------------------------------------

## Desain Program

### Song
Class `Song` digunakan untuk merepresentasikan satu buah lagu.

Properti utama:
- Judul lagu
- Referensi ke lagu selanjutnya

Class ini berperan sebagai node dalam linked list.

### Playlist
Class `Playlist` berfungsi sebagai pengelola data lagu.

Tanggung jawab utama:
- Menyimpan lagu pertama sebagai titik awal playlist
- Menambahkan lagu baru ke dalam playlist
- Menampilkan seluruh lagu yang tersimpan

### Main
Class `Main` digunakan sebagai driver program.  
Pada class ini dilakukan:
- Pembuatan objek playlist
- Penambahan beberapa lagu
- Pemanggilan method untuk menampilkan playlist

--------------------------------------------------------------------------------------------

## Hasil Program
Program akan menampilkan daftar lagu yang telah ditambahkan ke playlist, dimulai dari lagu pertama hingga terakhir, sesuai urutan penambahan.

## Catatan
Program ini dibuat sebagai latihan pemahaman konsep Linked List pada mata kuliah struktur data menggunakan bahasa Java.