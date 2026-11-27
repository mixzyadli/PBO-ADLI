import java.util.Scanner;

class RentalMotor {

    // PERTEMUAN 2: DATA TYPE DAN VARIABLE
    String namaPenyewa;
    String merkMotor;
    int lamaSewa;
    double hargaSewa;

    // PERTEMUAN 2: METHOD
    // Method untuk menampilkan daftar motor
    void tampilkanMotor() {
        System.out.println("\n===== DAFTAR MOTOR =====");
        System.out.println("1. Honda Beat  - Rp80.000/hari");
        System.out.println("2. Honda Vario - Rp100.000/hari");
        System.out.println("3. Yamaha NMAX  - Rp150.000/hari");
    }

    // PERTEMUAN 4: FUNCTION DAN PARAMETER
    // Parameter hari dan harga menerima data dari pemanggil
    // Return mengembalikan hasil perhitungan
    double hitungTotal(int hari, double harga) {
        return hari * harga;
    }

    // PERTEMUAN 4: FUNCTION DAN PARAMETER
    // Menghitung diskon berdasarkan total harga
    double hitungDiskon(double totalHarga) {

        // Jika total harga minimal Rp300.000, diskon 10%
        if (totalHarga >= 300000) {
            return totalHarga * 0.10;
        } else {
            return 0;
        }
    }

    // PERTEMUAN 4: FUNCTION DAN PARAMETER
    // Menampilkan bukti penyewaan dengan beberapa parameter
    void tampilkanBukti(
            String nama,
            String merk,
            int hari,
            double harga,
            double total,
            double diskon) {

        System.out.println("\n===== BUKTI PENYEWAAN =====");
        System.out.println("Nama Penyewa : " + nama);
        System.out.println("Merk Motor   : " + merk);
        System.out.println("Lama Sewa    : " + hari + " hari");
        System.out.println("Harga per Hari: Rp" + harga);
        System.out.println("Total Awal   : Rp" + total);
        System.out.println("Diskon       : Rp" + diskon);
        // Mengurangi total harga dengan diskon
        System.out.println("Total Bayar  : Rp" + (total - diskon));
    }

    // METHOD UTAMA
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        RentalMotor rental = new RentalMotor();

        // PERTEMUAN 3: CONTROL STATEMENT
        int ulang = 1;

        do {
            System.out.println("\n==============================");
            System.out.println("   SISTEM RENTAL MOTOR");
            System.out.println("==============================");

            System.out.print("Masukkan nama penyewa: ");
            rental.namaPenyewa = input.nextLine();

            // Memanggil method tampilkanMotor()
            rental.tampilkanMotor();

            System.out.print("\nPilih motor (1-3): ");
            int pilihan = input.nextInt();

            // PERTEMUAN 3: IF-ELSE
            if (pilihan == 1) {
                rental.merkMotor = "Honda Beat";
                rental.hargaSewa = 80000;

            } else if (pilihan == 2) {
                rental.merkMotor = "Honda Vario";
                rental.hargaSewa = 100000;

            } else if (pilihan == 3) {
                rental.merkMotor = "Yamaha NMAX";
                rental.hargaSewa = 150000;

            } else {
                System.out.println("Pilihan motor tidak tersedia!");
                input.nextLine();
                continue;
            }

            System.out.print("Lama sewa (hari): ");
            rental.lamaSewa = input.nextInt();

            // Memeriksa lama sewa
            if (rental.lamaSewa <= 0) {
                System.out.println("Lama sewa minimal 1 hari!");

            } else {

                // PERTEMUAN 4: MEMANGGIL FUNCTION
                double total = rental.hitungTotal(
                    rental.lamaSewa,
                    rental.hargaSewa
                );

                // PERTEMUAN 4: MEMANGGIL FUNCTION DISKON
                double diskon = rental.hitungDiskon(total);

                // PERTEMUAN 4: MEMANGGIL METHOD DENGAN PARAMETER
                rental.tampilkanBukti(
                    rental.namaPenyewa,
                    rental.merkMotor,
                    rental.lamaSewa,
                    rental.hargaSewa,
                    total,
                    diskon
                );
            }

            System.out.println("\n1. Rental Lagi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            ulang = input.nextInt();
            input.nextLine();

        } while (ulang == 1);

        System.out.println("\nTerima kasih telah menggunakan Rental Motor!");

        input.close();
    }
}