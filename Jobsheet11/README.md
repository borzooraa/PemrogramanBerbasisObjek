|  | Pemrograman Berbasis Objek |
| ----- | ----- |
| NIM | 254107020229 |
| Nama | Nurfakiyah Rahmadhani |
| Kelas | TI - 2G |
| Repository | https://github.com/borzooraa/PemrogramanBerbasisObjek |

# Praktikum Pertemuan 11: SOLID Principle dan Collections (Bank Mini)

Proyek Bank Mini ini dibuat secara bertahap mulai dari baseline berbasis array (Langkah 1–3), kemudian direfaktor menggunakan Java Collections Framework (LinkedHashMap), pencatatan riwayat transaksi (SRP), pemisahan penyimpanan berbasis interface (DIP), verifikasi OCP, LSP, ISP, hingga penambahan BusinessAccount sebagai tugas mandiri.

Catatan: Seluruh file .java disimpan dalam satu folder (default package, tanpa deklarasi package).

## Struktur Proyek

* Account.java
* AccountRepository.java
* Bank.java
* BusinessAccount.java
* CheckingAccount.java
* Customer.java
* InMemoryAccountRepository.java
* InsufficientBalanceException.java
* InterestBearing.java
* Main.java
* SavingsAccount.java
* Transaction.java
* TransactionType.java
* img/
  * 01-langkah3-baseline.png
  * 02-langkah6-dip-history.png
  * 03-tugas-business-account.png
  * 04-cek-ocp-bank.png (opsional)
  * 05-cek-isp-checking.png (opsional)
* README.md

## Cara Kompilasi dan Menjalankan

Jalankan perintah berikut di terminal dari dalam folder proyek:

javac -d out *.java

java -cp out Main

## Dokumentasi Output (Screenshot)

### 1. Langkah 3 — Baseline (Array)

Output 7 baris sebelum refactoring: penarikan 70000.0 ditolak, penarikan 30000.0 berhasil, bunga diterapkan pada rekening InterestBearing (A001, A003), serta biaya bulanan ditampilkan untuk semua rekening.

![Output Langkah 3](img/01-langkah3-baseline.png)

### 2. Langkah 6 — Collections, SRP (Transaction), dan DIP (AccountRepository)

Perilaku utama tetap sama dengan 7 baris sebelumnya, ditambah riwayat transaksi A003 (WITHDRAW 30000.0 dan DEPOSIT 1400.0). Bank kini bergantung pada interface AccountRepository dan tidak lagi mengelola Map secara langsung.

![Output Langkah 6](img/02-langkah6-dip-history.png)

### 3. Tugas Mandiri — BusinessAccount

BusinessAccount (A004, saldo minimum 1000000, tanpa InterestBearing) ditambahkan tanpa mengubah satu baris pun Account.java maupun Bank.java. Output menunjukkan A004 monthly fee: 0.0 (tanpa baris interest applied) serta informasi akun muncul pada printAllAccounts().

![Output Tugas BusinessAccount](img/03-tugas-business-account.png)

## 4. Verifikasi Langkah 7 (Opsional)

### OCP (Account.java dan Bank.java tidak menyebut kelas konkret)

![Cek OCP](img/04-cek-ocp-bank.png)

### ISP (CheckingAccount.java tidak mengimplementasikan InterestBearing)

![Cek ISP](img/05-cek-isp-checking.png)

## Jawaban Tugas Mandiri (2a–2c)

### (a) Prinsip SOLID yang dibuktikan ketika Account.java dan Bank.java tidak berubah

Penambahan BusinessAccount membuktikan Open/Closed Principle (OCP) karena kelas induk dan kelas Bank tertutup untuk diubah namun terbuka untuk diperluas melalui subclass dan override. Hal ini juga menunjukkan Liskov Substitution Principle (LSP) sebab BusinessAccount dapat menggantikan tipe Account di processMonthEnd() dan printAllAccounts() tanpa merusak alur program.

### (b) Mengapa BusinessAccount otomatis tidak dikenai bunga

BusinessAccount tidak mengimplementasikan interface InterestBearing sesuai Interface Segregation Principle (ISP), sehingga tidak dipaksa memiliki method bunga yang tidak relevan. Karena processMonthEnd() memeriksa acc instanceof InterestBearing (bukan instanceof SavingsAccount), A004 otomatis dilewati tanpa Bank.java perlu mengetahui keberadaan kelas BusinessAccount.

### (c) Mengapa Bank.java tidak perlu diubah jika repositori diganti ke database

Bank.java hanya bergantung pada abstraksi atau interface AccountRepository, bukan pada kelas konkret InMemoryAccountRepository. Dengan Dependency Inversion Principle (DIP) ini, implementasi penyimpanan berbasis database cukup mengimplementasikan AccountRepository dan disuntikkan melalui constructor Bank di Main.java tanpa menyentuh Bank.java.