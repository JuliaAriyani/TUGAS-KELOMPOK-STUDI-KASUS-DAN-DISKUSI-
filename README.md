Struktur Program

Interface KendaraanListrik

Mendefinisikan method isiBaterai().

Semua kendaraan listrik (MobilListrik, SepedaListrik) wajib mengimplementasi method ini.

interface KendaraanListrik {
    void isiBaterai();
}


Superclass Kendaraan

Atribut umum: merk, tahun.

Method umum:

nyalakanMesin()

matikanMesin()

deskripsi() (dapat dioverride oleh subclass).

class Kendaraan {
    protected String merk;
    protected int tahun;

    public Kendaraan(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    public void nyalakanMesin() { ... }
    public void matikanMesin() { ... }
    public void deskripsi() { ... }
}


Subclass Biasa

Mobil dan Motor mewarisi Kendaraan.

Keduanya override method deskripsi() agar sesuai dengan jenis kendaraan.

class Mobil extends Kendaraan { ... }
class Motor extends Kendaraan { ... }


Subclass dengan Interface

MobilListrik dan SepedaListrik mewarisi Kendaraan dan mengimplementasi KendaraanListrik.

Wajib mengisi method isiBaterai().

class MobilListrik extends Kendaraan implements KendaraanListrik { ... }
class SepedaListrik extends Kendaraan implements KendaraanListrik { ... }


Kelas Utama DemoKendaraan

Menggunakan Array of Object:

Kendaraan[] daftarKendaraan = new Kendaraan[4];


Menyimpan objek dari Mobil, Motor, MobilListrik, SepedaListrik.

Menggunakan looping untuk menampilkan perilaku setiap objek.

Memanfaatkan instanceof untuk memeriksa apakah kendaraan adalah listrik, lalu memanggil isiBaterai().

Konsep yang Ditunjukkan

Inheritance

Mobil, Motor, MobilListrik, dan SepedaListrik mewarisi class Kendaraan.

Polymorphism

Method deskripsi() di-override di setiap subclass.

Ketika dipanggil melalui referensi Kendaraan, hasilnya berbeda sesuai objek.

Interface

KendaraanListrik didefinisikan untuk kontrak kendaraan listrik.

MobilListrik dan SepedaListrik mengimplementasikan interface ini.

Array of Object

Semua objek kendaraan disimpan dalam satu array bertipe Kendaraan[].

Polymorphism terjadi saat objek dipanggil melalui loop array.

 Output:
Toyota mesin dinyalakan...
Mobil Toyota keluaran tahun 2020
Toyota mesin dimatikan...
--------------------
Honda mesin dinyalakan...
Motor Honda keluaran tahun 2019
Honda mesin dimatikan...
--------------------
Tesla mesin dinyalakan...
Mobil listrik Tesla tahun 2024
Mengisi baterai mobil listrik...
Tesla mesin dimatikan...
--------------------
Xiaomi mesin dinyalakan...
Sepeda listrik Xiaomi tahun 2023
Mengisi baterai sepeda listrik...
Xiaomi mesin dimatikan...
--------------------

Kesimpulan

Inheritance membuat kode lebih terstruktur dengan superclass Kendaraan.

Polymorphism membuat method deskripsi() fleksibel sesuai objeknya.

Interface memberikan kontrak khusus untuk kendaraan listrik.

Array of Object memudahkan pengelolaan banyak objek sekaligus.