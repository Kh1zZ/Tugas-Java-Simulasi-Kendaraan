# 🚗 Simulasi Kendaraan (Vehicle Simulation)

Proyek ini adalah aplikasi simulasi kendaraan berbasis bahasa pemrograman **Java** yang menerapkan konsep Pemrograman Berorientasi Objek (**Object-Oriented Programming - OOP**). Simulasi ini dirancang untuk memenuhi tugas kuliah dengan studi kasus berbagai tipe kendaraan seperti Mobil (Car), Drone, dan Sepeda Listrik (E-Bike).

---

## 👤 Informasi Mahasiswa
* **Nama** : Ahmad Falakhis Salam
* **NPM** : 10124059
* **Mata Kuliah** : Pemrograman Berorientasi Objek (Java)

---

## 🛠️ Konsep OOP yang Diterapkan
Aplikasi ini memanfaatkan berbagai pilar penting dalam OOP:
1. **Inheritance (Pewarisan)**: Kelas `Car`, `Drone`, dan `EBike` mewarisi properti serta metode dari kelas abstrak [Vehicle](file:///c:/Document/VSCODE%20Project/Java/TransportasiOto/Tugas-Java-Simulasi-Kendaraan/Vehicle.java).
2. **Polymorphism (Polimorfisme)**: Menggunakan array list bertipe `Vehicle` untuk menampung berbagai objek turunan dan memanggil method `move()` yang di-override oleh masing-masing kelas.
3. **Abstraction (Abstraksi)**: Menggunakan abstract class `Vehicle` dan interface `Rechargeable` untuk mendefinisikan kontrak perilaku kendaraan.
4. **Encapsulation (Enkapsulasi)**: Pembatasan akses variabel dengan modifier `protected` dan `private` serta penggunaan getter/setter untuk memvalidasi modifikasi data (seperti validasi energi tidak boleh negatif).

---

## 📊 Arsitektur & Hierarki Kelas

Berikut adalah visualisasi hubungan antar kelas dalam proyek simulasi ini:

```mermaid
classDiagram
    class Vehicle {
        <<Abstract>>
        #String name
        #int speed
        #int energi
        +Vehicle(String name, int speed, int energi)
        +getenergi() int
        +setenergi(int energi) void
        +move()* void
        +displayInfo() void
    }

    class Rechargeable {
        <<Interface>>
        +recharge()* void
    }

    class Car {
        -int temperature
        +Car(String name, int speed, int energi, int temperature)
        +move() void
    }

    class Drone {
        -int altitude
        -boolean isDestroyed
        +Drone(String name, int speed, int energi, int altitude)
        +move() void
        +recharge() void
    }

    class EBike {
        -int batteryHealth
        +EBike(String name, int speed, int energi, int batteryHealth)
        +move() void
        +recharge() void
    }

    Vehicle <|-- Car
    Vehicle <|-- Drone
    Vehicle <|-- EBike
    Rechargeable <|.. Drone
    Rechargeable <|.. EBike
```

---

## ⚙️ Detail Mekanisme Kendaraan

### 1. [Car (Mobil)](file:///c:/Document/VSCODE%20Project/Java/TransportasiOto/Tugas-Java-Simulasi-Kendaraan/Car.java)
* **Karakteristik**: Memiliki atribut tambahan `temperature` (suhu mesin).
* **Perilaku Gerak**:
  * Mengonsumsi energi sebanyak **15 unit** per gerakan.
  * Suhu mesin meningkat sebesar **20°C** per gerakan.
  * Jika suhu mesin mencapai **100°C atau lebih**, mobil mengalami **OVERHEATING** dan kecepatannya berkurang sebanyak **10 km/jam**.

### 2. [Drone](file:///c:/Document/VSCODE%20Project/Java/TransportasiOto/Tugas-Java-Simulasi-Kendaraan/Drone.java)
* **Karakteristik**: Memiliki atribut `altitude` (ketinggian terbang) dan status `isDestroyed`. Mengimplementasikan interface `Rechargeable`.
* **Perilaku Gerak**:
  * Mengonsumsi energi sebanyak **20 unit** per gerakan.
  * Memiliki sensor pertahanan udara: jika nama drone mengandung kata **"Drone ISRAELB2"**, maka drone akan langsung terdeteksi, **ditembak jatuh**, statusnya menjadi hancur (`isDestroyed`), dan energi langsung habis.
  * Drone yang hancur tidak dapat bergerak maupun di-*recharge*.
* **Recharge**: Menambah energi sebesar **30 unit**.

### 3. [EBike (Sepeda Listrik)](file:///c:/Document/VSCODE%20Project/Java/TransportasiOto/Tugas-Java-Simulasi-Kendaraan/EBike.java)
* **Karakteristik**: Memiliki atribut `batteryHealth` (kesehatan baterai). Mengimplementasikan interface `Rechargeable`.
* **Perilaku Gerak**:
  * Mengonsumsi energi sebesar **10 unit** per gerakan.
  * Kesehatan baterai (`batteryHealth`) berkurang sebesar **5%** per gerakan.
  * Jika kesehatan baterai turun di bawah **50%**, sepeda mengalami penurunan kecepatan sebesar **5 km/jam**.
* **Recharge**: Menambah energi sebesar **25 unit** dan memulihkan kesehatan baterai sebesar **10%**.

---

## 🧮 Rumus Kalkulasi Dinamis Simulasi

Parameter simulasi awal ditentukan secara dinamis berdasarkan data profil mahasiswa di kelas [Main.java](file:///c:/Document/VSCODE%20Project/Java/TransportasiOto/Tugas-Java-Simulasi-Kendaraan/Main.java):
* **Jumlah Huruf Nama** (`jumlahHuruf`): Dihitung dari nama lengkap tanpa spasi. Untuk "Ahmad Falakhis Salam" = **18 huruf**.
* **Jumlah Huruf Vokal** (`jumlahVokal`): Menentukan jumlah putaran/ronde simulasi. Untuk "Ahmad Falakhis Salam" (a, a, a, i, a, a) = **6 vokal** (6 Ronde).
* **Speed Awal**: `(duaDigitNPM * jumlahHuruf) % 120` $\rightarrow$ `(59 * 18) % 120 = 1062 % 120` = **102 km/jam**.
* **Energi Awal**: `(jumlahHuruf * 7) + 20` $\rightarrow$ `(18 * 7) + 20` = **146 unit**.

---

## 🚀 Cara Menjalankan Program

### Prasyarat
Pastikan Java Development Kit (JDK) versi 8 atau yang lebih baru sudah terinstal pada komputer Anda.

### Kompilasi & Eksekusi Lewat Terminal
1. Buka terminal atau command prompt di direktori root proyek ini (`Tugas-Java-Simulasi-Kendaraan`).
2. Kompilasi semua file java:
   ```bash
   javac -d . *.java
   ```
3. Jalankan kelas utama (`Main`):
   ```bash
   java TransportasiOto.Main
   ```

---

## 📂 Struktur Berkas Proyek
* `Vehicle.java` - Kelas dasar abstrak untuk semua tipe kendaraan.
* `Rechargeable.java` - Interface untuk fitur isi ulang energi.
* `Car.java` - Subkelas kendaraan darat dengan sistem temperatur.
* `Drone.java` - Subkelas kendaraan udara dengan sistem deteksi ancaman.
* `EBike.java` - Subkelas sepeda listrik dengan pelacakan kesehatan baterai.
* `Main.java` - Alur utama simulasi, logika penghitungan variabel nama/NPM, dan eksekusi per ronde.
