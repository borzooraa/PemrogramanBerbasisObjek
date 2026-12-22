|  | Pemrograman Berbasis Objek |
| ----- | ----- |
| NIM | 254107020229 |
| Nama | Nurfakiyah Rahmadhani |
| Kelas | TI - 2G |
| Repository | https://github.com/borzooraa/PemrogramanBerbasisObjek |

# Praktikum Pertemuan 13: Database dengan JDBC dan MySQL

Proyek `perpustakaan-jdbc` memigrasikan backend aplikasi perpustakaan (Pertemuan 12) dari penyimpanan memori (`ArrayList` statis) ke database relasional MySQL menggunakan JDBC (`mysql-connector-j`). Form `FrmKategori` dan `FrmBuku` tidak dibuat ulang—yang diganti adalah isi method backend (`DBHelper`, `Kategori`, `Buku`) serta penambahan penanganan error pelanggaran foreign key di `FrmKategori`.

## Struktur Proyek

- src/
  - backend/
    - Buku.java
    - DBHelper.java
    - Kategori.java
  - frontend/
    - FrmBuku.java
    - FrmKategori.java
    - TestBackend.java
    - TestKoneksi.java
- img/
  - cp1-dbperpus-join.png
  - cp2-test-koneksi.png
  - cp3-kategori-baca.png
  - cp4-kategori-tulis.png
  - cp4b-kategori-tulis.png
  - cp5-fk-error.png
  - cp6-buku-crud.png
  - cp7-phpmyadmin-akhir.png
- README.md

## Prasyarat & Persiapan

- JDK 17 atau lebih baru, Apache NetBeans, dan XAMPP (MySQL/MariaDB & phpMyAdmin).
- Driver `mysql-connector-j-x.y.z.jar` (Platform Independent ZIP) ditambahkan ke **Libraries** proyek di NetBeans.
- Database `dbperpus` diimpor dari berkas `dbperpus.sql` (starter pack Pertemuan 13) melalui phpMyAdmin.

## Dokumentasi Output (Screenshot)

### 1. Langkah 1 — Database `dbperpus` dan Query `JOIN`

Database `dbperpus` berhasil diimpor dengan dua tabel (`kategori` dan `buku`, masing-masing 3 baris awal). Query `JOIN` antara `buku` dan `kategori` menghasilkan 3 baris (`Timun Mas` / `Novel`, `Aljabar Linier` / `Referensi`, `Bintang Terang` / `Novel`).

![Checkpoint 1 - Database dan JOIN](img/cp1-dbperpus-join.png)

### 2. Langkah 2 — Koneksi JDBC (`DBHelper` & `TestKoneksi`)

Pengaturan koneksi database dipusatkan di `backend.DBHelper`. Pengujian melalui `frontend.TestKoneksi` berhasil mencetak `Koneksi berhasil ke database: dbperpus`.

![Checkpoint 2 - TestKoneksi](img/cp2-test-koneksi.png)

### 3. Langkah 3 — Membaca Data `Kategori` dari MySQL

Method `getById()`, `getAll()`, dan `search()` pada `Kategori.java` dialihkan ke MySQL menggunakan `PreparedStatement` dan `ResultSet`. Pengujian melalui `TestBackend` menghasilkan 4 baris yang sama seperti Pertemuan 12 dan `FrmKategori` menampilkan data langsung dari MySQL.

![Checkpoint 3 - Baca Kategori](img/cp3-kategori-baca.png)

### 4. Langkah 4 — Menulis Data `Kategori` (`save` & `delete`)

Kategori baru (`Majalah`) berhasil disimpan dan tetap ada setelah aplikasi ditutup lalu dibuka kembali. Kategori dengan tanda petik (`Sci-fi's`) juga tersimpan tanpa error karena parameter dikirim lewat tanda tanya (`?`).

![Checkpoint 4 - Tulis Kategori di FrmKategori](img/cp4-kategori-tulis.png)

Bukti verifikasi isi tabel `kategori` di phpMyAdmin yang menunjukkan data `Majalah` dan `Sci-fi's` benar-benar masuk ke database:

![Checkpoint 4b - Verifikasi Tabel Kategori di phpMyAdmin](img/cp4b-kategori-tulis.png)

### 5. Langkah 5 — Penanganan Error Foreign Key di `FrmKategori`

Pemanggilan `delete()` pada `btnHapusActionPerformed` dibungkus dengan `try-catch (RuntimeException ex)`. Ketika kategori `Novel` (yang masih dipakai oleh data buku) dihapus, muncul dialog peringatan dan baris tetap utuh di tabel.

![Checkpoint 5 - Dialog Error Foreign Key](img/cp5-fk-error.png)

### 6. Tugas Mandiri — `Buku.java` ke Database (JDBC + `JOIN`)

`Buku.java` dialihkan dari memori ke MySQL dengan query `JOIN` antara tabel `buku` dan `kategori` tanpa mengubah `FrmBuku` maupun `TestBackend`. Pengujian CRUD (tambah, ubah kategori, dan hapus) pada `FrmBuku` berjalan normal dan data tersimpan permanen.

![Checkpoint 6 - CRUD FrmBuku](img/cp6-buku-crud.png)

Verifikasi akhir isi tabel `kategori` dan `buku` di phpMyAdmin setelah seluruh pengujian tugas selesai:

![Checkpoint 7 - Verifikasi Akhir phpMyAdmin](img/cp7-phpmyadmin-akhir.png)

## Jawaban Tugas Mandiri (a–c)

### (a) Mengapa query ditulis dengan `?` pada `PreparedStatement`, dan apa yang terjadi pada `Sci-fi's` bila memakai penyambungan teks?

Tanda tanya (`?`) pada `PreparedStatement` memisahkan perintah SQL dari nilai parameter, sehingga input selalu diperlakukan sebagai data dan mencegah kerentanan *SQL injection*. Jika `Sci-fi's` disambung langsung ke string SQL, tanda petik tunggal di dalamnya akan menutup string query lebih awal sehingga merusak sintaks SQL dan menyebabkan error.

### (b) Konsep OOP apa yang membuat `FrmKategori` hampir tidak berubah, dan di bagian kode mana kontraknya ditulis?

Konsep yang memungkinkan hal ini adalah **abstraction** dan **information hiding** (enkapsulasi): form hanya tahu method apa yang dipanggil, bukan dari mana sumber datanya berasal. Kontrak tersebut ditulis pada tanda tangan (signature) method publik di `Kategori.java` seperti `getAll()`, `getById(int id)`, `search(String keyword)`, `save()`, dan `delete()` yang tetap sama persis antara versi memori dan versi database.

### (c) Satu kelebihan dan satu kekurangan dari `DBHelper.getConnection()` yang membuka koneksi baru di setiap operasi

Kelebihannya adalah implementasinya sederhana, mudah dipahami, dan aman dari kebocoran koneksi jika dipasangkan dengan *try-with-resources*. Kekurangannya adalah performanya lebih lambat karena harus membangun koneksi ulang ke server database pada setiap operasi dibandingkan menggunakan *connection pool*.