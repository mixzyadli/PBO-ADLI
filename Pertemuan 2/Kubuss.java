import java.util.Scanner;

public class Kubuss{
    public static void main(String[] args) {
        double sisi, volume, luaspermukaan;
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang sisi kubus: ");
        sisi = input.nextDouble();

        volume = sisi * sisi * sisi;
        luaspermukaan = 6 * sisi * sisi;

        System.out.println( " sisi kubus = " + sisi );
        System.out.println(" volume kubus = " + volume);
        System.out.println(" luaspermukaan kubus = " + luaspermukaan);

        input.close(); 

    }
}
