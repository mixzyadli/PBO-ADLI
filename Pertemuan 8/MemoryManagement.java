
public class MemoryManagement {

    public static void main(String[] args) {
        simulasiMemoryManagement();
    }

    public static void simulasiMemoryManagement() {
        System.out.println("\n===== MEMORY MANAGEMENT =====");

        // A. Typical Calling Sequence
        System.out.println("\nA. Typical Calling Sequence");
        System.out.println(
            "main() memanggil simulasiMemoryManagement()"
        );
        tampilkanSimpleVariables(3, 80000);

        // B. Call Frames - Simple Variables
        System.out.println("\nB. Call Frames - Simple Variables");
        tampilkanSimpleVariables(3, 80000);

        // C. Call Frames - Reference Variables
        System.out.println("\nC. Call Frames - Reference Variables");

        RentalMotor penyewa = new RentalMotor(
            "Adli", "12345", "08123456789"
        );

        tampilkanReferenceVariables(penyewa);
    }

    static void tampilkanSimpleVariables(int hari, double harga) {
        double total = hari * harga;

        System.out.println("Lama sewa: " + hari + " hari");
        System.out.println("Harga per hari: Rp" + harga);
        System.out.println("Total harga: Rp" + total);
    }

    static void tampilkanReferenceVariables(RentalMotor r) {
        System.out.println("Nama penyewa: " + r.getNama());
        System.out.println("Nomor KTP: " + r.getKTP());
        System.out.println("Nomor HP: " + r.getHP());
    }
}
