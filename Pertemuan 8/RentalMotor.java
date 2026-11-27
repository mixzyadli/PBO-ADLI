
public class RentalMotor {
    // Data penyewa
    private String nama, ktp, hp, motor;
    private int lama;
    private double harga;

    protected String kategori;

    // Constructor
    public RentalMotor() {
        kategori = "Motor";
    }

    public RentalMotor(String nama, String ktp, String hp) {
        this.nama = nama;
        this.ktp = ktp;
        this.hp = hp;
        this.kategori = "Motor";
    }

    // Setter dan Getter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setKTP(String ktp) {
        this.ktp = ktp;
    }

    public String getKTP() {
        return ktp;
    }

    public void setHP(String hp) {
        this.hp = hp;
    }

    public String getHP() {
        return hp;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public String getMotor() {
        return motor;
    }

    public void setLama(int lama) {
        this.lama = lama;
    }

    public int getLama() {
        return lama;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public double getHarga() {
        return harga;
    }
}

