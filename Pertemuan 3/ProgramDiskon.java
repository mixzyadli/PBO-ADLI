
import java.util.Scanner;

public class ProgramDiskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pembelian, diskon, total;

        System.out.print("Masukkan jumlah pembelian: Rp");
        pembelian = input.nextDouble();

        if (pembelian >= 100000) {
            diskon = pembelian * 0.10;
        } else {
            diskon = 0;
        }

        total = pembelian - diskon;

        System.out.println("Jumlah pembelian: Rp" + pembelian);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Total pembayaran: Rp" + total);
    }
}