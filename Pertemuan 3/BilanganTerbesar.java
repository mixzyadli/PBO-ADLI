import java.util.Scanner;

public class BilanganTerbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a, b;

        System.out.print(" Masukan Bilangan Pertama: " );
        a = input.nextInt();

        System.out.print(" Masukan Bilangan ke : ");
        b = input.nextInt();

        if (a > b) {
            System.out.println( " Bilangan Terbesar Adalah: " + a);
        } else if (b > a) {
            System.out.println( " Bilangan terbesar Adalah: "+ b);
        } else {
            System.out.println ("Semua bilangan sama Besarnya");
        }
    }
    
}
