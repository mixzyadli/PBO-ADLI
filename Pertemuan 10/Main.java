
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Hewan hewan = null;

        System.out.println("===== SIMULASI STRATEGI BERBURU =====");
        System.out.println("1. Elang");
        System.out.println("2. Ular");
        System.out.println("3. Burung Hantu");
        System.out.print("Pilih hewan yang ingin berburu: ");

        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                hewan = new Elang(
                    "Elang Jawa", "Pegunungan", 5, "Tikus"
                );
                break;

            case 2:
                hewan = new Ular(
                    "Ular Kobra", "Hutan", 3, "Katak"
                );
                break;

            case 3:
                hewan = new BurungHantu(
                    "Burung Hantu Putih", "Hutan", 4, "Tikus"
                );
                break;

            default:
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
        }

        System.out.println("----------------------------------");
        hewan.berburu();

        input.close();
    }
}
