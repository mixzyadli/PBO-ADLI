
public class Yamaha extends RentalMotor {

    public Yamaha(String nama, String ktp, String hp) {
        super(nama, ktp, hp);
    }

    @Override
    public void tampilkanInfoMotor() {
        System.out.println("\n===== MOTOR YAMAHA =====");
        System.out.println("Merek      : Yamaha");
        System.out.println("Nama Motor : " + getMotor());
        System.out.printf("Harga      : Rp%.0f/hari%n", getHarga());
    }
}
