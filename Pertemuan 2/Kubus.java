import java.util.Scanner;

public class Kubus {
    public static void main(String[] args) {
        Double sisi, volume, luaspermukaan;
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi kubus: ");
        sisi = input.nextDouble();
        
        volume = sisi * sisi * sisi;
        luaspermukaan = 6 * sisi * sisi;

        System.out.println("sisi kubus = " + sisi);
        System.out.println("Volume kubus = " + volume);

        System.out.println("Luas permukaan kubus = " + luaspermukaan);

        input.close();
    }
}
