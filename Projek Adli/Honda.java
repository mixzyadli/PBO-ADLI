
public class Honda extends RentalMotor {

    public Honda(String nama, String ktp, String hp) {
        super(nama, ktp, hp);
    }

    @Override
    public void tampilkanInfoMotor() {
        System.out.println("\n===== MOTOR HONDA =====");
        System.out.println("Merek      : Honda");
        System.out.println("Nama Motor : " + getMotor());
        System.out.printf("Harga      : Rp%.0f/hari%n", getHarga());
    }
}
