
public class SewaDiskon extends RentalMotor {

    public SewaDiskon(String nama, String ktp, String hp) {
        super(nama, ktp, hp);
    }

    @Override
    public double hitungDiskon(double total) {
        if (total >= 300000) {
            return total * 0.10;
        }
        return 0;
    }
}
