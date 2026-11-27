
public class MotorSewa extends RentalMotor {

    private String jenisMotor;

    public MotorSewa(String nama, String ktp, String hp) {
        super(nama, ktp, hp);
        this.kategori = "Motor Sewa";
    }

    public void setJenisMotor(String jenisMotor) {
        this.jenisMotor = jenisMotor;
    }

    public String getJenisMotor() {
        return jenisMotor;
    }
}
