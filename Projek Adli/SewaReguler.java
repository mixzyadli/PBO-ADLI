
public class SewaReguler extends RentalMotor {

    public SewaReguler(String nama, String ktp, String hp) {
        super(nama, ktp, hp);
    }

    @Override
    public double hitungDiskon(double total) {
        return 0;
    }
}
