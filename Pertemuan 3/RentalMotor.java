import java.util.Scanner;

// SESI 1: INTRODUCTION TO OBJECT ORIENTED PROGRAMMING
// CLASS: Cetak biru untuk sistem rental motor
class RentalMotor {

    // SESI 2: DATA TYPE DAN VARIABLE

    // Tipe data String untuk menyimpan nama penyewa
    String namaPenyewa;

    // Tipe data String untuk menyimpan merek motor
    String merkMotor;

    // Tipe data int untuk menyimpan lama sewa
    int lamaSewa;

    // Tipe data double untuk menyimpan harga sewa
    double hargaSewa;

    // SESI 2: METHOD
    // Method untuk menampilkan daftar motor
    void tampilkanMotor() {

        System.out.println("\n===== DAFTAR MOTOR =====");
        System.out.println("1. Honda Beat  - Rp80.000/hari");
        System.out.println("2. Honda Vario - Rp100.000/hari");
        System.out.println("3. Yamaha NMAX  - Rp150.000/hari");
    }

    // SESI 2: METHOD DAN PARAMETER
    // Method untuk menghitung total biaya sewa
    double hitungTotal(int hari, double harga) {

        // SESI 2: EXPRESSION
        // Menghitung harga sewa dikali lama sewa
        return hari * harga;
    }

    // METHOD untuk menampilkan bukti penyewaan
    void tampilkanBukti(double totalHarga) {

        System.out.println("\n===== BUKTI PENYEWAAN =====");
        System.out.println("Nama Penyewa : " + namaPenyewa);
        System.out.println("Merk Motor   : " + merkMotor);
        System.out.println("Lama Sewa    : " + lamaSewa + " hari");
        System.out.println("Harga per Hari: Rp" + hargaSewa);
        System.out.println("Total Bayar  : Rp" + totalHarga);
    }

    // METHOD UTAMA: Program dimulai dari main
    public static void main(String[] args) {

        // Membuat objek Scanner untuk input pengguna
        Scanner input = new Scanner(System.in);

        // SESI 1: OBJECT
        // Membuat objek dari class RentalMotor
        RentalMotor rental = new RentalMotor();

        // SESI 3: CONTROL STATEMENT
        // Perulangan do-while untuk mengulang menu
        int ulang = 1;

        do {

            System.out.println("\n==============================");
            System.out.println("   SISTEM RENTAL MOTOR");
            System.out.println("==============================");

            // Input nama penyewa
            System.out.print("Masukkan nama penyewa: ");
            rental.namaPenyewa = input.nextLine();

            // Menampilkan daftar motor
            rental.tampilkanMotor();

            // Input pilihan motor
            System.out.print("\nPilih motor (1-3): ");
            int pilihan = input.nextInt();

            // SESI 3: IF-ELSE
            // Menentukan motor berdasarkan pilihan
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

            // Input lama sewa
            System.out.print("Lama sewa (hari): ");
            rental.lamaSewa = input.nextInt();

            // SESI 3: IF-ELSE
            // Memeriksa apakah lama sewa valid
            if (rental.lamaSewa <= 0) {

                System.out.println("Lama sewa harus minimal 1 hari!");

            } else {

                // Memanggil method untuk menghitung total harga
                double total = rental.hitungTotal(
                    rental.lamaSewa,
                    rental.hargaSewa
                );

                // Menampilkan bukti penyewaan
                rental.tampilkanBukti(total);
            }

            // Menanyakan apakah pengguna ingin mengulang
            System.out.println("\n1. Rental Lagi");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            ulang = input.nextInt();

            // Membersihkan karakter newline
            input.nextLine();

        } while (ulang == 1);

        // Menampilkan pesan penutup
        System.out.println("\nTerima kasih telah menggunakan Rental Motor!");

        // Menutup Scanner
        input.close();
    }
}