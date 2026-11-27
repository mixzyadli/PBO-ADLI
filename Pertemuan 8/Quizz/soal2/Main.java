class Fruits {
    String nama;
    String warna;

    Fruits(String nama, String warna) {
        this.nama = nama;
        this.warna = warna;
    }

    void tampilkanData() {
        System.out.println("Nama Buah: " + nama);
        System.out.println("Warna: " + warna);
    }
}

class Apple extends Fruits {
    Apple(String warna) {
        super("Apel", warna);
    }
}

class Banana extends Fruits {
    Banana(String warna) {
        super("Pisang", warna);
    }
}

public class Main {
    public static void main(String[] args) {
        Apple apel = new Apple("Merah");
        Banana pisang = new Banana("Kuning");

        System.out.println("=== Buah Apel ===");
        apel.tampilkanData();

        System.out.println("\n=== Buah Pisang ===");
        pisang.tampilkanData();
    }
}
