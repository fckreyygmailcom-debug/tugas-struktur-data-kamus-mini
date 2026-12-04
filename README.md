PENJELASAN PROGRAM KAMUS MINI MENGGUNAKAN JAVA

Nama: Muhammad Reyhan Febiansyah

NIM: 202510370110281

Program Studi: Informatika

kelas : G


1. PENDAHULUAN

Program Kamus Mini merupakan aplikasi penerjemah sederhana yang dibuat menggunakan bahasa pemrograman Java. Aplikasi ini berfungsi untuk menerjemahkan kata dari Bahasa Inggris ke Bahasa Indonesia maupun sebaliknya.
Program ini menggunakan Java Swing untuk membuat tampilan aplikasi dan HashMap untuk menyimpan data kata beserta artinya.


3. PENJELASAN CODING

A. Import Library

Pada bagian awal program terdapat beberapa library yang digunakan, yaitu:

- javax.swing.* untuk membuat tampilan aplikasi.
- javax.swing.border.* untuk mengatur garis tepi dan tampilan komponen.
- java.awt.* untuk mengatur warna, ukuran, dan posisi komponen.
- java.util.HashMap untuk menggunakan struktur data HashMap.

B. Deklarasi Variabel

Pada bagian ini terdapat dua HashMap, yaitu inggrisIndonesia dan indonesiaInggris.

Keduanya digunakan untuk menyimpan pasangan kata dan terjemahannya. HashMap pertama digunakan untuk menerjemahkan Bahasa Inggris ke Indonesia, sedangkan HashMap kedua digunakan untuk menerjemahkan Bahasa Indonesia ke Inggris.

Selain itu, terdapat variabel untuk kolom input, hasil terjemahan, status aplikasi, pilihan bahasa, dan warna tampilan.

C. Constructor

Constructor merupakan bagian yang dijalankan ketika aplikasi dibuat.

Pada bagian ini program mengisi data kamus, mengatur judul aplikasi, ukuran jendela, posisi jendela, dan tampilan utama.

Constructor juga digunakan untuk membuat seluruh komponen yang dibutuhkan aplikasi.

D. Tampilan Aplikasi

Tampilan aplikasi dibuat menggunakan Java Swing.

Beberapa komponen yang digunakan adalah:

- JFrame sebagai jendela utama.
- JPanel sebagai tempat untuk mengelompokkan komponen.
- JLabel untuk menampilkan tulisan.
- JTextField untuk memasukkan kata.
- JButton sebagai tombol terjemahkan.
- JComboBox untuk memilih arah penerjemahan.

Tampilan dibuat dengan warna biru dan ungu serta panel putih agar aplikasi lebih mudah digunakan.

E. Method buatLabel()

Method buatLabel() digunakan untuk membuat tulisan atau label dengan format yang sama.

Method ini mengatur jenis huruf, ukuran tulisan, dan warna. Dengan adanya method ini, pembuatan label menjadi lebih sederhana.

F. Method isiKamus()

Method isiKamus() digunakan untuk memasukkan data kata ke dalam kamus.

Data awal disimpan menggunakan Array dua dimensi. Setiap pasangan data terdiri dari kata Bahasa Inggris dan terjemahan Bahasa Indonesia.

Selanjutnya, program menggunakan perulangan for-each untuk memasukkan semua pasangan kata ke dalam dua HashMap.

Contohnya:

- Apple = Apel
- Book = Buku
- House = Rumah
- Water = Air

Dengan cara tersebut, kata dapat dicari dari kedua arah bahasa.

G. Method terjemahkan()

Method terjemahkan() merupakan bagian utama dari program karena digunakan untuk melakukan proses penerjemahan.

Pertama, program mengambil kata yang dimasukkan pengguna. Kemudian, fungsi trim() digunakan untuk menghapus spasi di awal dan akhir kata, sedangkan toLowerCase() digunakan untuk mengubah huruf menjadi huruf kecil.

Setelah itu, program memeriksa apakah kolom input kosong. Jika kosong, program akan memberikan pesan peringatan.

Jika kata sudah dimasukkan, program menentukan HashMap berdasarkan pilihan bahasa. Apabila kata ditemukan, hasil terjemahan akan ditampilkan. Jika tidak ditemukan, program memberikan informasi bahwa kata tersebut belum tersedia di kamus.

H. Method tampilkanHasil()

Method tampilkanHasil() digunakan untuk menampilkan hasil penerjemahan pada bagian hasil aplikasi.

Dengan method ini, hasil yang ditemukan dapat ditampilkan tanpa harus menulis kode pengaturan label secara berulang.

I. Class GradientPanel

Class GradientPanel digunakan untuk membuat background dengan warna gradasi biru dan ungu.

Bagian ini menggunakan Graphics2D dan GradientPaint untuk menggambar warna gradasi pada seluruh area panel.

J. Main Method

Main method merupakan bagian awal ketika program dijalankan.

Di dalamnya terdapat SwingUtilities.invokeLater() yang digunakan untuk menjalankan pembuatan tampilan aplikasi pada thread khusus Swing.

Kemudian objek KamusMini dibuat sehingga seluruh tampilan dan fungsi aplikasi dapat dijalankan.


3. STRUKTUR DATA YANG DIGUNAKAN

Dalam program ini terdapat beberapa konsep struktur data, yaitu:

   1. Array Dua Dimensi

   Digunakan untuk menyimpan daftar pasangan kata Bahasa Inggris dan Bahasa Indonesia sebelum dimasukkan ke HashMap.

   2. HashMap

   Digunakan untuk menyimpan pasangan kata dan artinya. HashMap mempermudah proses pencarian berdasarkan kata yang dimasukkan.

   3. Perulangan For-Each

   Digunakan untuk membaca seluruh data yang terdapat di dalam Array dan memasukkannya ke HashMap.

   4. Percabangan If-Else

   Digunakan untuk menentukan arah penerjemahan dan memeriksa apakah kata yang dicari tersedia di dalam kamus.



4. CARA KERJA PROGRAM

Proses kerja aplikasi Kamus Mini adalah sebagai berikut:

1. Pengguna membuka aplikasi.
2. Pengguna memilih arah penerjemahan.
3. Pengguna memasukkan kata pada kolom input.
4. Pengguna menekan tombol terjemahkan.
5. Program mencari kata di dalam HashMap sesuai pilihan bahasa.
6. Jika kata ditemukan, hasil terjemahan akan ditampilkan.
7. Jika kata tidak ditemukan, aplikasi akan menampilkan pesan peringatan.


5. KESIMPULAN

Berdasarkan program yang telah dibuat, dapat disimpulkan bahwa aplikasi Kamus Mini merupakan aplikasi penerjemah sederhana menggunakan bahasa Java dan Java Swing.
Program ini menerapkan konsep Struktur Data, terutama Array dan HashMap. Array digunakan untuk menyimpan data awal, sedangkan HashMap digunakan untuk menyimpan dan mencari pasangan kata beserta terjemahannya.
Dengan adanya aplikasi ini, pengguna dapat menerjemahkan kata dari Bahasa Inggris ke Bahasa Indonesia maupun sebaliknya dengan cara yang sederhana dan mudah digunakan.
