// Interface
interface KendaraanListrik {
    void isiBaterai();
}

// Superclass
class Kendaraan {
    protected String merk;
    protected int tahun;

    public Kendaraan(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    public void nyalakanMesin() {
        System.out.println(merk + " mesin dinyalakan...");
    }

    public void matikanMesin() {
        System.out.println(merk + " mesin dimatikan...");
    }

    public void deskripsi() {
        System.out.println("Kendaraan " + merk + " keluaran tahun " + tahun);
    }
}

// Subclass Mobil
class Mobil extends Kendaraan {
    public Mobil(String merk, int tahun) {
        super(merk, tahun);
    }

    @Override
    public void deskripsi() {
        System.out.println("Mobil " + merk + " keluaran tahun " + tahun);
    }
}

// Subclass Motor
class Motor extends Kendaraan {
    public Motor(String merk, int tahun) {
        super(merk, tahun);
    }

    @Override
    public void deskripsi() {
        System.out.println("Motor " + merk + " keluaran tahun " + tahun);
    }
}

// Subclass SepedaListrik
class SepedaListrik extends Kendaraan implements KendaraanListrik {
    public SepedaListrik(String merk, int tahun) {
        super(merk, tahun);
    }

    @Override
    public void deskripsi() {
        System.out.println("Sepeda listrik " + merk + " keluaran tahun " + tahun);
    }

    @Override
    public void isiBaterai() {
        System.out.println("Mengisi baterai sepeda listrik...");
    }
}

// Subclass MobilListrik
class MobilListrik extends Kendaraan implements KendaraanListrik {
    public MobilListrik(String merk, int tahun) {
        super(merk, tahun);
    }

    @Override
    public void deskripsi() {
        System.out.println("Mobil listrik " + merk + " keluaran tahun " + tahun);
    }

    @Override
    public void isiBaterai() {
        System.out.println("Mengisi baterai mobil listrik...");
    }
}

public class DemoKendaraan {
    public static void main(String[] args) {
        Kendaraan[] daftarKendaraan = new Kendaraan[4];
        daftarKendaraan[0] = new Mobil("Toyota", 2020);
        daftarKendaraan[1] = new Motor("Honda", 2019);
        daftarKendaraan[2] = new MobilListrik("Tesla", 2024);
        daftarKendaraan[3] = new SepedaListrik("Xiaomi", 2023);

        for (Kendaraan k : daftarKendaraan) {
            k.nyalakanMesin();
            k.deskripsi();

            if (k instanceof KendaraanListrik) {
                KendaraanListrik kl = (KendaraanListrik) k;
                kl.isiBaterai();
            }

            k.matikanMesin();
            System.out.println("--------------------");
        }
    }
}
