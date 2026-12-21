|  | Pemrograman Berbasis Objek |
|--|--|
| NIM | 254107020229 |
| Nama | Nurfakiyah Rahmadhani |
| Kelas | TI - 2G |
| Repository | https://github.com/borzooraa/PemrogramanBerbasisObjek |

# JOBSHEET 6 - INHERITANCE (PEWARISAN)

## Percobaan 1 - Single Inheritance dengan extends (ClassA dan ClassB)

- Checkpoint Langkah 7

![cp1_l7](img/cp1_l7.png)

Setelah ClassB ditambah extends ClassA, hasilnya menampilkan nilai x: 20, nilai y: 30, nilai z: 5, dan jumlah: 55.

### Pertanyaan Percobaan 1

1. Error di Langkah 5 muncul karena ClassB belum jadi turunan ClassA, jadi ClassB tidak kenal variabel x dan y di method getJumlah(). Pesan error pertamanya ada di ClassB.java baris 11: cannot find symbol, symbol: variable x, location: class ClassB.

![p1_pt1](img/p1_pt1.png)

2. Baris yang diubah adalah deklarasi ClassB menjadi public class ClassB extends ClassA. Artinya ClassB mewarisi ClassA. Di sini ClassA adalah superclass (induk) dan ClassB adalah subclass (anak).

![p1_pt2](img/p1_pt2.png)

3. Atribut dan method yang bisa dipakai objek hitung:
   - Dari ClassA: x, y, dan getNilai().
   - Dari ClassB: z, getNilaiZ(), dan getJumlah().

4. Boleh karena ClassB sudah mewarisi ClassA dan atribut x di ClassA bersifat public, jadi bisa langsung dipakai oleh objek ClassB.

5. Risikonya adalah data jadi kurang aman karena class lain bisa langsung mengubah nilai x dan y seenaknya tanpa lewat pengecekan atau setter.

6. Kalau ditulis public class ClassB extends ClassA, ClassD, program akan error saat dikompilasi. Artinya di Java satu class cuma boleh punya satu superclass langsung.

![p1_pt6a](img/p1_pt6a.png)

![p1_pt6b](img/p1_pt6b.png)

## Percobaan 2 - Hak Akses pada Pewarisan (private dan protected)

- Checkpoint Langkah 6 (Perbaikan A - protected)

![cp2_l6a](img/cp2_l6a.png)

![cp2_l6b](img/cp2_l6b.png)

Program jalan dan hasilnya menampilkan nilai x: 20, nilai y: 30, nilai z: 5, dan jumlah: 55.

- Checkpoint Langkah 7 (Perbaikan B - private + getter)

![cp2_l7a](img/cp2_l7a.png)

![cp2_l7b](img/cp2_l7b.png)

![cp2_l7c](img/cp2_l7c.png)

Hasilnya sama dengan Perbaikan A (jumlah: 55), tapi atribut x dan y tetap aman karena masih private.

### Pertanyaan Percobaan 2

1. Error muncul di file ClassB.java baris 15 dengan pesan x has private access in ClassA dan y has private access in ClassA. Di MainPercobaan2 tidak error karena di sana cuma memanggil method yang public saja.

![p2_pt1a](img/p2_pt1a.png)

![p2_pt1b](img/p2_pt1b.png)

2. Karena private cuma bisa diakses di dalam class tempat atribut itu dibuat. Jadi ClassB tidak bisa langsung memakai x dan y milik ClassA.

3. Boleh karena method setX() bersifat public dan ada di dalam ClassA. Nilai x tetap tersimpan di objek hitung bagian ClassA.

4. Perbaikan A (protected) membolehkan subclass dan class satu package mengakses atribut secara langsung. Perbaikan B (private + getter) lebih aman karena data tetap disembunyikan dan diakses lewat method. Untuk program sungguhan lebih baik pilih Perbaikan B.

5. Kalau beda package:
   - Jika protected: ClassB masih bisa mengaksesnya.
   - Jika default (tanpa modifier): ClassB tidak bisa mengaksesnya.

## Percobaan 3 - Kata Kunci this dan super (Bangun dan Tabung)

- Checkpoint Langkah 4

![cp3_l4](img/cp3_l4.png)

Hasilnya menampilkan Volume Tabung adalah: 942.0.

- Checkpoint Langkah 5 (Eksperimen 1 - ganti super.phi dengan this.phi)

![cp3_l5a](img/cp3_l5a.png)

![cp3_l5b](img/cp3_l5b.png)

Hasilnya tetap sama: Volume Tabung adalah: 942.0.

- Checkpoint Langkah 6 (Eksperimen 2 - atribut dengan nama sama r = 5)

![cp3_l6](img/cp3_l6.png)

Setelah baris volume, muncul r = 5, this.r = 5, dan super.r = 10.

### Pertanyaan Percobaan 3

1. Kata kunci super di super.phi = phi dan super.r = r dipakai untuk menunjuk atribut phi dan r milik superclass (Bangun), bukan parameter method.

2. Pada super.phi * super.r * super.r * this.t, super menunjuk atribut dari Bangun, sedangkan this.t menunjuk atribut t milik Tabung sendiri.

3. Tabung bisa mengakses phi dan r karena sudah extends Bangun dan modifiernya protected. Kalau diubah jadi private, akan error karena subclass tidak bisa akses atribut private langsung.

4. Tidak berubah, tetap 942.0. Karena di Tabung tidak ada atribut lain yang bernama phi, jadi this.phi tetap mengarah ke phi milik Bangun.

5. Nilai r dan this.r jadi 5 karena merujuk ke r milik Tabung, sedangkan super.r bernilai 10 karena merujuk ke r milik Bangun. Kita wajib pakai super. kalau ada atribut di subclass yang namanya sama dengan superclass.

## Percobaan 4 - Konstruktor dan Multilevel Inheritance (ClassA, ClassB, ClassC)

- Checkpoint Langkah 3

![cp4_l3](img/cp4_l3.png)

Hasilnya mencetak berurutan: konstruktor A dijalankan, konstruktor B dijalankan, lalu konstruktor C dijalankan.

- Checkpoint Langkah 4 (Modifikasi 1 - super() di baris pertama)

![cp4_l4](img/cp4_l4.png)

Hasilnya sama persis dengan Langkah 3.

### Pertanyaan Percobaan 4

1. ClassA adalah superclass dari ClassB. ClassB disebut berperan ganda karena jadi subclass dari ClassA sekaligus superclass dari ClassC. ClassC adalah subclass dari ClassB.

2. Karena di Java, saat objek subclass dibuat, konstruktor superclass-nya otomatis dijalankan lebih dulu untuk menyiapkan bagian induknya.

3. Karena walaupun kita tidak menulis super();, Java tetap otomatis menambahkannya di baris pertama konstruktor subclass.

4. Melanggar aturan bahwa super() harus ada di baris pertama dalam konstruktor. Tujuannya supaya bagian superclass siap dulu sebelum kode subclass jalan.

5. Urutan saat new ClassC() dijalankan:
   1. Konstruktor ClassC() dipanggil.
   2. super() di ClassC memanggil ClassB().
   3. super() di ClassB memanggil ClassA().
   4. ClassA() mencetak konstruktor A dijalankan.
   5. Kembali ke ClassB(), mencetak konstruktor B dijalankan.
   6. Kembali ke ClassC(), mencetak konstruktor C dijalankan.

## Percobaan 5 - Konstruktor Berparameter dan Overriding (Komputer, Desktop, Laptop)

- Checkpoint Langkah 4

![cp5_l4](img/cp5_l4.png)

Hasilnya menampilkan info Desktop (Merk Dell sampai Printer Canon), info Laptop (Merk Asus sampai Resolusi Layar 720p), lalu Komputer Dell dinyalakan.

### Pertanyaan Percobaan 5

1. super(merk, memory, cpu) dipakai untuk memanggil konstruktor Komputer. Baris itu mengisi merk, kapasitasMemory, dan kecepatanCPU, sedangkan baris setelahnya mengisi printer milik Desktop.

2. Di Percobaan 5 error karena Komputer tidak punya konstruktor kosong. Di Percobaan 4 tidak error karena ClassA dan ClassB punya konstruktor tanpa parameter.

3. Istilahnya overriding. Kalau super.showInfo() dihapus dari Desktop, yang tampil cuma baris Printer saja.

![p5_pt3a](img/p5_pt3a.png)

![p5_pt3b](img/p5_pt3b.png)

4. Kalau pakai @Override dan nama method salah ketik (showinfo), program gagal kompilasi. Kalau tanpa @Override, program tetap jalan tapi showinfo dianggap method baru. Manfaat @Override adalah mencegah salah ketik saat overriding.

5. Saat new Workstation(...) dibuat, konstruktor yang jalan berurutan adalah Komputer, lalu Desktop, lalu Workstation.

![p5_pt5](img/p5_pt5.png)

![p5_pt54](img/p5_pt54.png)

## Tugas Mandiri

### Tugas 1 - Pegawai, Dosen, dan DaftarGaji

- Checkpoint Tugas 1

![cpT1](img/cpT1.png)

Hasilnya menampilkan Budi: 1500000 dan Siti: 2700000.

Pertanyaan Analisis Tugas 1:
- (a) Array Pegawai[] bisa menampung objek Dosen karena Dosen adalah turunan dari Pegawai.
- (b) Saat getGaji() dipanggil pada objek Dosen, yang jalan adalah method getGaji() milik Dosen.

### Tugas 2 - Televisi dan TelevisiModern

- Checkpoint Tugas 2

![cpT2](img/cpT2.png)

Hasilnya menampilkan Channel aktif: 1, Channel aktif sekarang: 20, Sedang memainkan DVD: kosong, dan Sedang memainkan DVD: The Matrix.

Uji Tambahan: Saat tv.pindahChannel(150) dipanggil, channel tetap 20 karena 150 melebihi jumlahChannel (100). Atribut channelAktif tidak bisa diubah langsung dari MainTugas2 karena bersifat private.

### Tugas 4 - Jawab Singkat

1. Perbedaan is-a dan has-a:
   - is-a (inheritance): sebuah class merupakan turunan dari class lain. Contohnya Dosen adalah Pegawai.
   - has-a (aggregation/composition): sebuah class memiliki objek dari class lain sebagai atributnya. Contohnya DaftarGaji memiliki kumpulan Pegawai.

2. Ringkasan aturan pewarisan:
   Member private tidak bisa diakses langsung oleh subclass, harus lewat getter atau setter. Member protected bisa diakses langsung oleh subclass meskipun beda package dan oleh class lain satu package. Konstruktor tidak diwariskan, tapi konstruktor superclass selalu jalan duluan lewat super(...) di baris pertama konstruktor subclass.