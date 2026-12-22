|  | Pemrograman Berbasis Objek |
| ----- | ----- |
| NIM | 254107020229 |
| Nama | Nurfakiyah Rahmadhani |
| Kelas | TI - 2G |
| Repository | https://github.com/borzooraa/PemrogramanBerbasisObjek |

# Praktikum Pertemuan 12: GUI dan Event Handling dengan Java Swing (NetBeans Matisse)

Proyek perpustakaan ini mengimplementasikan antarmuka grafis (GUI) berbasis Java Swing menggunakan Apache NetBeans dengan pemisahan lapisan `backend` (`Kategori`, `Buku`) dan `frontend` (`FrmKategori`, `FrmBuku`). `FrmKategori` disusun menggunakan NetBeans Matisse, `backend.Kategori` diberi override `toString()` agar `JComboBox` menampilkan nama kategori, dan tugas mandiri `FrmBuku` disusun menggunakan kode Swing (`JFrame`, `GridBagLayout`, `FlowLayout`, `BorderLayout`, `JScrollPane`, `JTable`, `JComboBox<Kategori>`) lengkap dengan CRUD serta validasi judul.

## Struktur Proyek

* `backend/Kategori.java`
* `backend/Buku.java`
* `frontend/FrmKategori.java`
* `frontend/FrmBuku.java`
* `img/`
  * `cp1-test-backend.png`
  * `cp2-frmkategori-design.png`
  * `cp3-frmkategori-tampil.png`
  * `cp4-frmkategori-simpan.png`
  * `cp5-frmkategori-crud.png`
  * `cp5b-frmkategori-crud.png`
  * `pt1-frmbuku-crud.png`
* `README.md`

## Dokumentasi Output (Screenshot)

### 1. Checkpoint 1 — Verifikasi Backend

Output pengujian awal lapisan `backend` sebelum menghubungkan ke form Swing.

![Output Checkpoint 1](img/cp1-test-backend.png)

### 2. Checkpoint 2 — Desain `FrmKategori` (Matisse)

Tata letak awal `FrmKategori` di NetBeans Matisse dengan properti `title` bernilai `Data Kategori`.

![Desain FrmKategori](img/cp2-frmkategori-design.png)

### 3. Checkpoint 3 — Tampilan Awal Data Kategori

Window `FrmKategori` menampilkan data awal dari database, `ID Kategori` bernilai `0`, dan field input kosong setelah perbaikan logging.

![Tampilan Awal FrmKategori](img/cp3-frmkategori-tampil.png)

### 4. Checkpoint 4 — Simpan, Ubah, dan Validasi Input

Pengujian `btnSimpanActionPerformed` dan `btnTambahBaruActionPerformed`, termasuk penyimpanan data baru, pembaruan data, serta dialog validasi saat nama kategori kosong.

![Simpan FrmKategori](img/cp4-frmkategori-simpan.png)

### 5. Checkpoint 5 — CRUD Lengkap & Dialog Konfirmasi

Pengujian `mouseClicked` pada `tblKategori`, konfirmasi hapus `JOptionPane`, penghapusan baris, serta reset form.

![CRUD FrmKategori](img/cp5-frmkategori-crud.png)

### 6. Checkpoint 5b — Pencarian Data Kategori

Pengujian fitur pencarian (`btnCariActionPerformed`) pada `FrmKategori` menggunakan `Kategori().search(...)`.

![Search FrmKategori](img/cp5b-frmkategori-crud.png)

### 7. Tugas Mandiri — `FrmBuku`

`FrmBuku` menampilkan `cmbKategori` dengan nama kategori (hasil override `toString()`), tabel `ID`, `Kategori`, `Judul`, `Penulis`, dan `Penerbit`, serta alur tambah, ubah, hapus, cari, dan validasi judul wajib diisi.

![CRUD FrmBuku](img/pt1-frmbuku-crud.png)

## Kode Kunci

### Override `toString()` (`backend/Kategori.java`)

```java
@Override
public String toString() {
    return nama;
}