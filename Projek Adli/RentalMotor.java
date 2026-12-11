
public class RentalMotor {
    private String nama;
    private String ktp;
    private String hp;
    private String motor;
    private String jenisMotor;
    private int lama;
    private double harga;

    public RentalMotor(String nama, String ktp, String hp) {
        this.nama = nama;
        this.ktp = ktp;
        this.hp = hp;
    }

    public String getNama() {
        return nama;
    }

    public String getKTP() {
        return ktp;
    }

    public String getHP() {
        return hp;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public String getJenisMotor() {
        return jenisMotor;
    }

    public void setJenisMotor(String jenisMotor) {
        this.jenisMotor = jenisMotor;
    }

    public int getLama() {
        return lama;
    }

    public void setLama(int lama) {
        this.lama = lama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public double hitungTotal() {
        return lama * harga;
    }

    public void tampilkanInfoMotor() {
        System.out.println("Informasi motor rental");
    }

}
