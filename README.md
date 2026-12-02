# PROJECT-ASAS

## IDENTITAS SISWA
* NAMA LENGKAP: PANCA WIJAYA PUTRA YANSA
* KELAS: X-PPLG
* NO ABSEN: 26

  ## DESKRIPSI APLIKASI

  Perpustakaan Mini merupakan aplikasi berbasis Java yang dibuat untuk membantu pengelolaan data buku dalam sebuah perpustakaan. Aplikasi ini memiliki enam fitur utama, yaitu menambahkan data buku, menampilkan data buku, mengubah data buku, menghapus data buku, melakukan peminjaman buku, dan melakukan pengembalian buku.

  ## CARA MENJALANKAN KODE DI VISUAL STUDIO CODE

  Berikut langkah-langkah menjalankan aplikasi menggunakan Visual Studio Code.

1. Buka aplikasi Visual Studio Code.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Pastikan ekstensi Extension Pack for Java sudah terpasang.
4. Buat folder proyek dengan nama PerpustakaanMini.
5. Buat file Java dengan nama PerpustakaanMini.java.
6. Masukkan seluruh kode program ke dalam file tersebut.
7. Simpan file menggunakan Ctrl + S.
8. Buka terminal melalui menu Terminal, kemudian pilih New Terminal.
9. Masukkan perintah javac PerpustakaanMini.java untuk melakukan kompilasi.
10. Masukkan perintah java PerpustakaanMini untuk menjalankan aplikasi.

Setelah berhasil dijalankan, menu utama Perpustakaan Mini akan muncul pada terminal.


## USE CASE DIAGRAM
USE CASE DIAGRAM <img width="1122" height="847" alt="Usecase diagram" src="https://github.com/user-attachments/assets/b7fb1451-6a2e-4006-84e6-a1c9458a3d46" />

## PROGRAM PERPUSTAKAAN DENGAN BAHASA JAVA
* `PerpustakaanMini.java`

## CARA MENGGUNAKAN SETIAP FITUR

A. TAMBAH DATA BUKU

1. Pilih menu nomor 1 pada menu utama.
2. Sistem akan menampilkan form penambahan buku.
3. Masukkan judul buku yang ingin ditambahkan.
4. Masukkan nama penulis buku.
5. Sistem memeriksa apakah judul dan penulis sudah diisi.
6. Sistem memeriksa apakah kapasitas penyimpanan masih tersedia.
7. Jika kapasitas penuh, penambahan buku akan ditolak.
8. Jika data valid, judul dan penulis disimpan ke dalam array.
9. Status buku secara otomatis ditetapkan menjadi Tersedia.
10. Sistem menampilkan pesan bahwa buku berhasil ditambahkan.

B. TAMPILKAN DATA BUKU

1. Pilih menu nomor 2 pada menu utama.
2. Sistem akan menjalankan fitur tampilkan data buku.
3. Sistem memeriksa jumlah buku yang tersimpan.
4. Jika belum ada buku, sistem menampilkan pesan bahwa data belum tersedia.
5. Jika terdapat data, sistem menampilkan tabel buku.
6. Setiap buku memiliki nomor urut.
7. Sistem menampilkan judul buku.
8. Sistem menampilkan nama penulis.
9. Sistem menampilkan status ketersediaan buku.
10. Sistem menampilkan jumlah buku dan kapasitas maksimal penyimpanan.

C. UBAH DATA BUKU

1. Pilih menu nomor 3 pada menu utama.
2. Sistem akan menampilkan daftar buku.
3. Masukkan nomor buku yang ingin diubah.
4. Sistem menampilkan judul dan penulis saat ini.
5. Masukkan judul baru jika ingin mengubah judul.
6. Masukkan nama penulis baru jika ingin mengubah penulis.
7. Jika judul dikosongkan, judul sebelumnya tidak berubah.
8. Jika penulis dikosongkan, penulis sebelumnya tidak berubah.
9. Jika kedua input dikosongkan, perubahan dibatalkan.
10. Sistem menyimpan perubahan dan menampilkan pesan berhasil.

D. HAPUS DATA BUKU

1. Pilih menu nomor 4 pada menu utama.
2. Sistem akan menampilkan daftar buku.
3. Masukkan nomor buku yang ingin dihapus.
4. Sistem memeriksa apakah nomor buku valid.
5. Sistem memeriksa status peminjaman buku.
6. Jika buku sedang dipinjam, penghapusan akan ditolak.
7. Jika buku tersedia, sistem melanjutkan proses penghapusan.
8. Data buku setelah posisi yang dihapus akan digeser.
9. Jumlah buku akan dikurangi satu.
10. Sistem menampilkan pesan bahwa buku berhasil dihapus.

E. PEMINJAMAN BUKU

1. Pilih menu nomor 5 pada menu utama.
2. Sistem akan menampilkan daftar buku.
3. Masukkan nomor buku yang ingin dipinjam.
4. Sistem memeriksa apakah nomor buku valid.
5. Sistem memeriksa status ketersediaan buku.
6. Jika buku sedang dipinjam, transaksi akan ditolak.
7. Jika buku tersedia, sistem melanjutkan proses peminjaman.
8. Status buku diubah menjadi Dipinjam.
9. Sistem menampilkan pesan bahwa buku berhasil dipinjam.
10. Status terbaru dapat dilihat melalui fitur Tampilkan Data Buku.

F. PENGEMBALIAN BUKU

1. Pilih menu nomor 6 pada menu utama.
2. Sistem akan menampilkan daftar buku.
3. Masukkan nomor buku yang ingin dikembalikan.
4. Sistem memeriksa apakah nomor buku valid.
5. Sistem memeriksa status peminjaman buku.
6. Jika buku sudah tersedia, proses pengembalian akan ditolak.
7. Jika buku sedang dipinjam, sistem melanjutkan proses pengembalian.
8. Status buku diubah menjadi Tersedia.
9. Sistem menampilkan pesan bahwa buku berhasil dikembalikan.
10. Status terbaru dapat dilihat melalui fitur Tampilkan Data Buku.

G. VALIDASI INPUT ANGKA

1. Sistem meminta pengguna memasukkan angka.
2. Input dibaca menggunakan Scanner.
3. Input disimpan sementara dalam bentuk String.
4. Sistem menggunakan Integer.parseInt() untuk mengubah input menjadi integer.
5. Sistem menghapus spasi di awal dan akhir input menggunakan trim().
6. Jika input berupa angka yang valid, nilai dikembalikan.
7. Jika input bukan angka, sistem mengalami NumberFormatException.
8. Kesalahan ditangani menggunakan try-catch.
9. Jika terjadi kesalahan, method mengembalikan nilai -1.
10. Program dapat melanjutkan proses tanpa berhenti akibat input yang salah.

H. VALIDASI NOMOR BUKU

1. Sistem memeriksa jumlah buku yang tersedia.
2. Jika jumlah buku kosong, proses pemilihan dihentikan.
3. Sistem menampilkan tabel data buku.
4. Pengguna diminta memasukkan nomor buku.
5. Sistem memeriksa nomor yang dimasukkan.
6. Nomor buku harus lebih besar atau sama dengan 1.
7. Nomor buku tidak boleh melebihi jumlah buku.
8. Jika nomor tidak valid, sistem menampilkan pesan kesalahan.
9. Jika nomor valid, sistem mengurangi nomor dengan satu untuk mendapatkan indeks array.
10. Indeks tersebut digunakan untuk mengakses data buku.

I. DATA AWAL PERPUSTAKAAN

1. Program menjalankan method isiDataAwal() ketika pertama kali dimulai.
2. Sistem memasukkan buku berjudul Laskar Pelangi.
3. Penulis buku pertama adalah Andrea Hirata.
4. Sistem memasukkan buku berjudul Bumi Manusia.
5. Penulis buku kedua adalah Pramoedya Ananta Toer.
6. Sistem memasukkan buku berjudul Negeri 5 Menara.
7. Penulis buku ketiga adalah Ahmad Fuadi.
8. Ketiga buku diberikan status Tersedia.
9. Variabel jumlahBuku ditetapkan menjadi 3.
10. Seluruh data awal siap digunakan ketika menu utama ditampilkan.

J. KELUAR DARI APLIKASI

1. Pengguna memilih menu nomor 0.
2. Sistem menerima pilihan keluar.
3. Program menjalankan case 0 pada struktur switch.
4. Sistem menampilkan pesan terima kasih.
5. Program tidak menjalankan fitur lainnya.
6. Program memeriksa kondisi perulangan do-while.
7. Nilai variabel pilihan adalah 0.
8. Kondisi pilihan != 0 menghasilkan nilai false.
9. Perulangan menu utama dihentikan.
10. Program selesai dijalankan.

CATATAN

Aplikasi Perpustakaan Mini menggunakan array sebagai media penyimpanan data. Oleh karena itu, data yang ditambahkan, diubah, atau dihapus hanya tersimpan selama program berjalan. Setelah aplikasi ditutup, seluruh perubahan data akan hilang karena aplikasi belum menggunakan database atau penyimpanan permanen.

Kapasitas maksimal penyimpanan adalah 20 buku dengan tiga buku yang telah dimasukkan sebagai data awal.

## output program 
TAMPILAN AWAL <img width="1920" height="1080" alt="Screenshot 2026-12-02 08 57 24" src="https://github.com/user-attachments/assets/28d3808d-6a0a-4614-81c6-d86d48dfe900" />




PILIHAN 1<img width="1920" height="1080" alt="Screenshot 2026-12-02 08 57 47" src="https://github.com/user-attachments/assets/d63cf262-2902-49ca-8004-3a4da2c31e06" />

PILIHAN 2 <img width="1920" height="1080" alt="Screenshot 2026-12-02 08 58 03" src="https://github.com/user-attachments/assets/c46bdbe8-fba1-45b8-aff1-06bd58e60780" />

PILIHAN 3 <img width="1920" height="1080" alt="Screenshot 2026-12-02 08 58 30" src="https://github.com/user-attachments/assets/6caf3200-0ac3-4579-9924-7cf8a9bb3f4a" />

PILIHAN  4 <img width="1920" height="1080" alt="Screenshot 2026-12-02 08 58 54" src="https://github.com/user-attachments/assets/09294c9f-324f-4099-80f2-67aaff0681d8" />

PILIHAN 5 <img width="1920" height="1080" alt="Screenshot 2026-12-02 08 59 07" src="https://github.com/user-attachments/assets/c3f66bf8-43e6-44ba-b72a-7332e72072e3" />

PILIHAN 6 <img width="1920" height="1080" alt="Screenshot 2026-12-02 08 59 22" src="https://github.com/user-attachments/assets/35a72580-29c5-43c9-a6a1-561c77184c93" />

PILIHAN 0 <img width="1920" height="1080" alt="Screenshot 2026-12-02 08 59 30" src="https://github.com/user-attachments/assets/b26b9916-0303-4684-bf2a-7b9b3e4b6def" />

## MOCKUP UI 

LINK UI PADA WEB FIGMA

https://www.figma.com/design/Gwh7aLneLq6PSOOVpgMGCF/Perpustakaan-Mini-%E2%80%94-Dashboard?node-id=0-1&t=tjFAmTyHOfJ4Xes5-1

<img width="1307" height="849" alt="Screenshot 2026-12-02 09 08 42" src="https://github.com/user-attachments/assets/db71c4a7-da35-41d6-9935-0bb8084e39df" />

<img width="1309" height="860" alt="Screenshot 2026-12-02 09 08 58" src="https://github.com/user-attachments/assets/3141c8bd-f81c-4e3f-9327-a843499547ec" />

<img width="1309" height="860" alt="Screenshot 2026-12-02 09 09 08" src="https://github.com/user-attachments/assets/0c9a94df-7b3f-4c08-9bee-abcef4e75f6a" />

<img width="1309" height="860" alt="Screenshot 2026-12-02 09 09 19" src="https://github.com/user-attachments/assets/7894dd80-0da3-45a3-bfff-187493079d0b" />

<img width="1309" height="860" alt="Screenshot 2026-12-02 09 10 04" src="https://github.com/user-attachments/assets/8816295f-cd1b-4838-85ab-9b6d04a8394f" />
