|  | Pemrograman Berbasis Objek |
| ----- | ----- |
| NIM | 254107020229 |
| Nama | Nurfakiyah Rahmadhani |
| Kelas | TI - 2G |
| Repository | https://github.com/borzooraa/PemrogramanBerbasisObjek |

# JOBSHEET 10 - ABSTRACT CLASS DAN INTERFACE

## Percobaan 1 - Abstract Class

* Checkpoint Langkah 6

![cp1_l6](img/cp1_l6.png)

Output menampilkan Namaku Ani dengan cara bergerak kucing (Berjalan dengan KAKI, "tap..tap.."), dan Namaku Budi dengan cara bergerak ikan (Berenang dengan SIRIP, "wush..wush..").

### Pertanyaan Percobaan 1

1. Di class Program dibuat objek Kucing dan Ikan yang lalu disimpan ke atribut bertipe Hewan milik Ani dan Budi lewat method peliharaHewan(). Saat ajakPeliharaanJalanJalan() dipanggil, baris this.hewanPeliharaan.bergerak() menghasilkan output berbeda karena objek asli yang disimpan Ani adalah Kucing sedangkan milik Budi adalah Ikan, jadi method bergerak() yang jalan mengikuti objek aslinya masing-masing.

2. Error kompilasi saat menambahkan baris Hewan hewan = new Hewan(); karena abstract class tidak bisa dibuat objeknya langsung dengan new.

![p1_pt2a](img/p1_pt2a.png)

![p1_pt2b](img/p1_pt2b.png)

3. Tidak boleh, selama class turunannya bukan abstract class. Saat method bergerak() dihapus dari class Ikan, terjadi error kompilasi karena Ikan wajib meng-override semua abstract method milik induknya (Hewan).

![p1_pt3a](img/p1_pt3a.png)

![p1_pt3b](img/p1_pt3b.png)

4. Terjadi error kompilasi karena aturan Java mengharuskan class yang memiliki minimal satu abstract method harus dideklarasikan sebagai abstract class juga.

![p1_pt4a](img/p1_pt4a.png)

![p1_pt4b](img/p1_pt4b.png)

## Percobaan 2 - Interface

* Checkpoint Langkah 7

![cp2_l7](img/cp2_l7.png)

Output menampilkan sertifikat cumlaude untuk Dini (Sarjana) dan Elok (Pascasarjana) setelah baris pemanggilan untuk mhsBiasa dikomentari.

### Pertanyaan Percobaan 2

1. Error terjadi pada baris pakRektor.beriSertifikatCumlaude(mhsBiasa); dengan pesan error incompatible types: Mahasiswa cannot be converted to ICumlaude. Ini karena class Mahasiswa tidak meng-implements interface ICumlaude. Cara memperbaikinya adalah dengan mengomentari atau menghapus baris tersebut.

2. Bisa, karena objek sarjanaCumlaude bertipe Sarjana yang mewarisi class Mahasiswa, sehingga otomatis punya method kuliahDiKampus().

3. Tidak bisa, karena parameter mahasiswaCumlaude di class Rektor bertipe interface ICumlaude yang hanya mengenal method lulus() dan meraihIPKTinggi(), tidak mengenal kuliahDiKampus().

4. Saat kata kunci public pada method lulus() di class Sarjana dihapus, terjadi error kompilasi (attempting to assign weaker access privileges). Ini karena method di dalam interface otomatis bersifat public, sehingga saat di-override di class turunannya hak aksesnya tidak boleh lebih rendah (tidak boleh default/package-private).

![p2_pt4a](img/p2_pt4a.png)

![p2_pt4b](img/p2_pt4b.png)

## Percobaan 3 - Multiple Interface

* Checkpoint Langkah 5

![cp3_l5](img/cp3_l5.png)

Output menampilkan sertifikat MAWAPRES untuk Elok (kompetisi dan jurnal INTERNASIONAL) setelah baris pemanggilan untuk sarjanaCumlaude dikomentari.

### Pertanyaan Percobaan 3

1. Terjadi error kompilasi karena modifier method di dalam interface tidak boleh protected atau private (untuk abstract method). Semua abstract method di interface otomatis bersifat public abstract.

![p3_pt1a](img/p3_pt1a.png)

![p3_pt1b](img/p3_pt1b.png)

2. Baris IBerprestasi prestasi = new IBerprestasi(); error karena interface tidak punya constructor dan tidak bisa dibuat objeknya langsung dengan new.

3. Class Sarjana dimodifikasi supaya ikut meng-implements IBerprestasi dan mengisi kedua method-nya dengan keterangan NASIONAL. Setelah itu komentar pada baris pemanggilan beriSertifikatMawapres(sarjanaCumlaude) di Program dibuka.

![p3_pt3](img/p3_pt3.png)

## Tugas - Binatang, Singa, Keledai, dan Gorilla

* Checkpoint Tugas

![cpT1](img/cpT1.png)

Output menampilkan data Keledai (Herbivora, Tumbuhan, Abu-Abu), Gulali (Karnivora + Herbivora, Daging + Tumbuhan, Hitam Manis), dan CingaCing (Karnivora, Daging, Coklat). Class Gorilla meng-implements kedua interface IKarnivora dan IHerbivora sekaligus, tapi cukup menuliskan satu method displayMakan() karena nama dan parameternya sama persis.