|  | Pemrograman Berbasis Objek |
| ----- | ----- |
| NIM | 254107020229 |
| Nama | Nurfakiyah Rahmadhani |
| Kelas | TI - 2G |
| Repository | https://github.com/borzooraa/PemrogramanBerbasisObjek |

# JOBSHEET 9 - POLIMORFISME

## Percobaan 1 - Bentuk Dasar Polimorfisme

- Checkpoint Langkah 3 (GambaranDasar)

![cp1_l3](img/cp1_l3.png)

Output menampilkan a menunjuk objek Deer, a2 menunjuk objek Lion, dan v menunjuk objek Deer. Ini sesuai karena Deer dan Lion adalah turunan Animal, dan hanya Deer yang meng-implements Vegetarian.

- Checkpoint Langkah 9 (MainPercobaan1)

![cp1_l9](img/cp1_l9.png)

Output menampilkan e menunjuk objek PermanentEmployee, e menunjuk objek InternshipEmployee, p menunjuk objek PermanentEmployee, dan p menunjuk objek ElectricityBill.

### Eksperimen Percobaan 1
- Mengaktifkan baris Vegetarian v2 = l; menghasilkan error kompilasi: incompatible types: Lion cannot be converted to Vegetarian.
- Menambahkan p = iEmp; dan e = eBill; di MainPercobaan1 menghasilkan error kompilasi: incompatible types: InternshipEmployee cannot be converted to Payable, dan incompatible types: ElectricityBill cannot be converted to Employee.

### Pertanyaan Percobaan 1
1. Class yang merupakan turunan dari Employee adalah InternshipEmployee dan PermanentEmployee.
2. Class yang meng-implements interface Payable adalah PermanentEmployee dan ElectricityBill.
3. Variabel e bertipe Employee bisa diisi pEmp dan iEmp karena keduanya adalah subclass dari Employee (relasi is-a).
4. Variabel p bertipe Payable bisa diisi pEmp dan eBill karena keduanya meng-implements interface Payable.
5. Error pada p = iEmp; terjadi karena InternshipEmployee tidak meng-implements Payable. Error pada e = eBill; terjadi karena ElectricityBill bukan turunan Employee. Ini sama seperti error Vegetarian v2 = l; karena Lion tidak meng-implements Vegetarian.
6. Tipe referensi adalah tipe variabel yang ditulis di kode (contohnya Animal), yang dicek saat kompilasi. Tipe objek adalah tipe asli objek yang dibuat dengan new di memori (contohnya Deer), yang terlihat saat program berjalan lewat getClass().
7. Kesimpulannya, polimorfisme memungkinkan satu referensi bertipe superclass atau interface menunjuk ke berbagai objek subclass atau implementor-nya.

## Percobaan 2 - Virtual Method Invocation

- Checkpoint Langkah 2

![cp2_l2](img/cp2_l2.png)

Output menampilkan info Dedik (pegawai tetap dengan gaji 500) dua kali, dipisahkan garis.

- Checkpoint Langkah 3

![cp2_l3](img/cp2_l3.png)

Saat e diarahkan ke objek iEmp, baris e.getEmployeeInfo() yang sama sekarang menampilkan info Sunarto (pegawai magang 5 bulan).

### Eksperimen Percobaan 2
- Memanggil e.getSalary() setelah e = iEmp; menghasilkan error kompilasi: cannot find symbol: method getSalary(), location: variable e of type Employee.

### Pertanyaan Percobaan 2
1. Hasilnya sama karena variabel e dan pEmp sama-sama menunjuk ke objek PermanentEmployee yang sama (Dedik), sehingga method getEmployeeInfo() yang jalan juga versi PermanentEmployee.
2. e.getEmployeeInfo() disebut pemanggilan virtual karena tipe referensinya (Employee) berbeda dengan tipe objek aslinya (PermanentEmployee), jadi method yang jalan ditentukan saat program berjalan. Sedangkan pEmp.getEmployeeInfo() tipe referensi dan objeknya sama.
3. Virtual method invocation adalah pemanggilan method hasil overriding lewat referensi polimorfik. Disebut virtual karena method yang dikenali compiler (dari tipe referensi) berbeda dengan method yang benar-benar dijalankan JVM (dari tipe objek aslinya).
4. Karena objek yang ditunjuk variabel e berubah dari PermanentEmployee menjadi InternshipEmployee, jadi method yang dijalankan otomatis mengikuti objek terbarunya.
5. Karena compiler hanya mengenal method yang ada di tipe referensi (Employee), dan di class Employee tidak ada method getSalary().

## Percobaan 3 - Heterogeneous Collection

- Checkpoint Langkah 2

![cp3_l2](img/cp3_l2.png)

Output menampilkan info Dedik (pegawai tetap) dan Sunarto (pegawai magang) dengan format masing-masing, lalu total tagihan bulan ini = 1025 (525 dari gaji plus bonus Dedik ditambah 500 dari listrik 5 kWH x 100).

### Eksperimen Percobaan 3
- Mengaktifkan baris Employee[] e2 = {pEmp, iEmp, eBill}; menghasilkan error kompilasi: incompatible types: ElectricityBill cannot be converted to Employee.

### Pertanyaan Percobaan 3
1. Array e bisa menampung pEmp dan iEmp karena keduanya sama-sama turunan dari Employee.
2. Array p bisa menampung pEmp dan eBill karena keduanya sama-sama meng-implements interface Payable.
3. Error terjadi karena ElectricityBill bukan turunan dari Employee, sehingga tidak boleh masuk ke array bertipe Employee.
4. Karena di dalam perulangan berlaku virtual method invocation seperti di Percobaan 2: meskipun pemanggilannya sama (emp.getEmployeeInfo()), versi method yang dijalankan mengikuti tipe objek asli pada tiap elemen array.

## Percobaan 4 - Polymorphic Argument, instanceof, dan Casting Objek

- Checkpoint Langkah 3

![cp4_l3](img/cp4_l3.png)

Output menampilkan pembayaran listrik 500 beserta infonya, pembayaran Dedik 525 beserta infonya, lalu info Dedik diikuti pesan harus dibayar bulanan, dan info Sunarto diikuti pesan tidak perlu dibayar.

### Eksperimen Percobaan 4
- Menambahkan ow.pay(iEmp); di MainPercobaan4 menghasilkan error kompilasi: incompatible types: InternshipEmployee cannot be converted to Payable.
- Menjalankan Eksperimen4 lolos kompilasi, tetapi gagal saat dijalankan dengan error ClassCastException karena objek aslinya InternshipEmployee tidak bisa di-cast ke PermanentEmployee.

### Pertanyaan Percobaan 4
1. Bisa karena parameter pay() bertipe Payable, dan baik ElectricityBill maupun PermanentEmployee sama-sama meng-implements Payable.
2. Tujuannya supaya satu method pay() bisa menerima berbagai jenis objek yang bisa dibayar (tidak perlu bikin method pay() terpisah untuk tiap class).
3. Karena InternshipEmployee tidak meng-implements Payable, jadi ditolak oleh compiler.
4. instanceof dipakai untuk mengecek apakah objek yang ditunjuk referensi p benar-benar bertipe ElectricityBill sebelum di-cast, supaya aman dari error saat program berjalan.
5. Casting diperlukan karena tipe referensi Payable hanya mengenal method getPaymentAmount(), tidak mengenal getBillInfo(). Agar bisa memanggil getBillInfo(), p harus di-cast dulu menjadi ElectricityBill.
6. Di Eksperimen4 kode lolos kompilasi karena PermanentEmployee adalah subclass dari Employee (compiler menganggap casting-nya mungkin terjadi). Tapi saat dijalankan gagal karena objek aslinya adalah InternshipEmployee. Pemeriksaan instanceof mencegah error ini dengan memastikan tipe objek aslinya cocok dulu sebelum melakukan casting.

## Tugas Mandiri

### Tugas 1 - Permainan Zombie, Barrier, dan Plant

- Checkpoint Tugas 1

![cpT1](img/cpT1.png)

Sebelum dihancurkan: Health WalkingZombie = 100 (level 1), Health JumpingZombie = 100 (level 2), dan Barrier Strength = 100. Setelah 4 kali dihancurkan: Health WalkingZombie = 42, Health JumpingZombie = 66, dan Barrier Strength = 64.

Pertanyaan Analisis Tugas 1:
- (a) Karena parameter doDestroy() bertipe interface Destroyable, dan baik WalkingZombie, JumpingZombie (lewat Zombie), maupun Barrier sama-sama meng-implements Destroyable.
- (b) Tipe referensinya adalah Destroyable (parameter d). Tipe objeknya bergantian sesuai argumen yang dikirim: WalkingZombie, JumpingZombie, dan Barrier. Versi destroyed() yang jalan mengikuti objek aslinya masing-masing.
- (c) Akan terjadi error kompilasi karena Zombie adalah abstract class sehingga tidak bisa dibuat objeknya langsung dengan new. Pesan errornya: Zombie is abstract; cannot be instantiated.

### Tugas 2 - Heterogeneous Collection, instanceof, dan Casting

- Checkpoint Tugas 2

![cpT2](img/cpT2.png)

Setelah seluruh elemen array dihancurkan 4 kali lalu elemen Zombie disembuhkan (heal), output menampilkan WalkingZombie dengan Health = 46, JumpingZombie dengan Health = 92, dan Barrier Strength = 64.

Pertanyaan Analisis Tugas 2:
- (a) Karena array harus bisa menampung objek Barrier juga. Barrier bukan turunan Zombie, tapi sama-sama meng-implements Destroyable.
- (b) Karena tipe referensi elemen array adalah Destroyable yang hanya mengenal method destroyed(), tidak mengenal method heal(). Jadi harus di-cast ke Zombie dulu.
- (c) Kode tetap lolos kompilasi tapi akan error saat dijalankan (ClassCastException) karena objek Barrier tidak bisa di-cast menjadi Zombie.

### Tugas 3 - Prediksi Hasil Kompilasi

- Checkpoint Tugas 3 (Bukti CekTugas3.java)

![cpT3](img/cpT3.png)

| Pernyataan | Prediksi | Alasan |
| --- | --- | --- |
| Zombie z = new WalkingZombie(100, 1); | OK | WalkingZombie adalah subclass dari Zombie (upcasting). |
| Destroyable d = z; | OK | Zombie meng-implements Destroyable (upcasting implisit). |
| Zombie z2 = d; | Error kompilasi | Tipe Destroyable tidak bisa langsung dimasukkan ke Zombie tanpa casting eksplisit. |
| Zombie z3 = (Zombie) d; | OK | Downcasting eksplisit, dan objek asli di dalam d memang WalkingZombie (turunan Zombie). |
| Zombie z4 = new Zombie(100, 1); | Error kompilasi | Zombie adalah abstract class sehingga tidak bisa diinstansiasi langsung. |
| Destroyable d2 = new Plant(); | Error kompilasi | Plant tidak meng-implements interface Destroyable. |
| Zombie z5 = new JumpingZombie(100, 2); WalkingZombie w = (WalkingZombie) z5; | Error saat dijalankan (ClassCastException) | Lolos kompilasi karena sama-sama turunan Zombie, tapi gagal saat dijalankan karena objek aslinya JumpingZombie, bukan WalkingZombie. |