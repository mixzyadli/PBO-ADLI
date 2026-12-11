
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    static String[] motorList = {
        "Honda Beat", "Honda Vario", "Honda PCX",
        "Honda Scoopy", "Yamaha NMAX", "Yamaha Aerox",
        "Yamaha Fazzio", "Yamaha Mio"
    };

    static double[] hargaList = {
        80000, 100000, 150000, 90000,
        150000, 130000, 100000, 80000
    };

    static int[] stok = {5, 4, 3, 4, 4, 3, 3, 5};

    static String[] riwayat = new String[100];
    static String[] rentalAktif = new String[100];

    static int jumlahRiwayat = 0;
    static int jumlahAktif = 0;
    static int nomorID = 1;

    static String waktuSekarang() {
        return LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );
    }

    static void tampilkanMotor() {
        System.out.println("\n===== DAFTAR STOK MOTOR =====");

        for (int i = 0; i < motorList.length; i++) {
            System.out.printf(
                "%d. %s - Rp%.0f/hari | Stok: %d%n",
                i + 1, motorList[i], hargaList[i], stok[i]
            );
        }
    }

    static void prosesRental() {
        if (jumlahRiwayat >= riwayat.length ||
            jumlahAktif >= rentalAktif.length) {
            System.out.println("Kapasitas transaksi sudah penuh!");
            return;
        }

        System.out.print("Nama penyewa: ");
        String nama = input.nextLine();

        System.out.print("Nomor KTP: ");
        String ktp = input.nextLine();

        System.out.print("Nomor HP: ");
        String hp = input.nextLine();

        System.out.println("\n===== PILIH MEREK MOTOR =====");
        System.out.println("1. Honda");
        System.out.println("2. Yamaha");
        System.out.print("Pilih merek: ");

        int merek = input.nextInt();
        input.nextLine();

        if (merek != 1 && merek != 2) {
            System.out.println("Pilihan merek tidak valid!");
            return;
        }

        // Membuat objek sesuai merek yang dipilih
        RentalMotor r;

        if (merek == 1) {
            r = new Honda(nama, ktp, hp);
            r.setJenisMotor("Honda");
        } else {
            r = new Yamaha(nama, ktp, hp);
            r.setJenisMotor("Yamaha");
        }

        // Menampilkan model motor sesuai merek
        System.out.println("\n===== PILIH MODEL MOTOR =====");

        int[] pilihanIndex = new int[4];
        int jumlahPilihan = 0;

        for (int i = 0; i < motorList.length; i++) {
            if ((merek == 1 && motorList[i].startsWith("Honda")) ||
                (merek == 2 && motorList[i].startsWith("Yamaha"))) {

                pilihanIndex[jumlahPilihan] = i;

                System.out.printf(
                    "%d. %s - Rp%.0f/hari | Stok: %d%n",
                    jumlahPilihan + 1,
                    motorList[i],
                    hargaList[i],
                    stok[i]
                );

                jumlahPilihan++;
            }
        }

        System.out.print("Pilih model motor (1-4): ");
        int pilih = input.nextInt();
        input.nextLine();

        if (pilih < 1 || pilih > jumlahPilihan) {
            System.out.println("Pilihan motor tidak valid!");
            return;
        }

        int index = pilihanIndex[pilih - 1];

        if (stok[index] <= 0) {
            System.out.println("Stok motor habis!");
            return;
        }

        r.setMotor(motorList[index]);
        r.setHarga(hargaList[index]);

        // Polymorphism: method mengikuti objek Honda atau Yamaha
        r.tampilkanInfoMotor();

        System.out.print("Lama sewa (hari): ");
        r.setLama(input.nextInt());
        input.nextLine();

        if (r.getLama() <= 0) {
            System.out.println("Minimal sewa 1 hari!");
            return;
        }

        double total = r.hitungTotal();

        System.out.println("\n===== TOTAL PEMBAYARAN =====");
        System.out.printf("Lama sewa  : %d hari%n", r.getLama());
        System.out.printf("Total bayar: Rp%.0f%n", total);

        System.out.println("\n===== METODE PEMBAYARAN =====");
        System.out.println("1. Tunai");
        System.out.println("2. Transfer");
        System.out.println("3. QRIS");
        System.out.print("Pilih pembayaran: ");

        int metode = input.nextInt();
        input.nextLine();

        if (metode < 1 || metode > 3) {
            System.out.println("Metode pembayaran tidak tersedia!");
            return;
        }

        String pembayaran;

        if (metode == 1) {
            pembayaran = "Tunai";
        } else if (metode == 2) {
            pembayaran = "Transfer";
        } else {
            pembayaran = "QRIS";
        }

        String data = "ID: " + nomorID
            + " | Nama: " + r.getNama()
            + " | KTP: " + r.getKTP()
            + " | HP: " + r.getHP()
            + " | Motor: " + r.getMotor()
            + " | Jenis Motor: " + r.getJenisMotor()
            + " | Lama: " + r.getLama() + " hari"
            + " | Bayar: Rp" + String.format("%.0f", total)
            + " | Metode: " + pembayaran
            + " | Waktu: " + waktuSekarang();

        riwayat[jumlahRiwayat] = data;
        jumlahRiwayat++;

        rentalAktif[jumlahAktif] = nomorID + " | "
            + r.getNama() + " | " + r.getKTP()
            + " | " + r.getMotor();

        jumlahAktif++;
        stok[index]--;

        System.out.println("\n===== BUKTI RENTAL =====");
        System.out.println(data);
        System.out.println("Stok tersisa: " + stok[index]);

        nomorID++;
    }

    static void tampilkanAktif() {
        System.out.println("\n===== RENTAL AKTIF =====");

        if (jumlahAktif == 0) {
            System.out.println("Belum ada rental aktif.");
        } else {
            for (int i = 0; i < jumlahAktif; i++) {
                System.out.println(rentalAktif[i]);
            }
        }
    }

    static void tampilkanRiwayat() {
        System.out.println("\n===== RIWAYAT PEMBAYARAN =====");

        if (jumlahRiwayat == 0) {
            System.out.println("Belum ada riwayat pembayaran.");
        } else {
            for (int i = 0; i < jumlahRiwayat; i++) {
                System.out.println(riwayat[i]);
            }
        }
    }

    static void pengembalian() {
        tampilkanAktif();

        if (jumlahAktif == 0) {
            return;
        }

        System.out.print("Masukkan ID transaksi: ");
        int id = input.nextInt();
        input.nextLine();

        for (int i = 0; i < jumlahAktif; i++) {
            String[] data = rentalAktif[i].split(" \\| ");

            if (Integer.parseInt(data[0]) == id) {
                for (int j = 0; j < motorList.length; j++) {
                    if (motorList[j].equals(data[3])) {
                        stok[j]++;
                        break;
                    }
                }

                System.out.println("Motor berhasil dikembalikan.");
                System.out.println("Waktu kembali: " + waktuSekarang());

                for (int j = i; j < jumlahAktif - 1; j++) {
                    rentalAktif[j] = rentalAktif[j + 1];
                }

                jumlahAktif--;
                rentalAktif[jumlahAktif] = null;
                return;
            }
        }

        System.out.println("ID transaksi tidak ditemukan!");
    }

    public static void main(String[] args) {
        int menu;

        do {
            System.out.println("\n===== SISTEM RENTAL MOTOR =====");
            System.out.println("1. Rental Motor");
            System.out.println("2. Rental Aktif");
            System.out.println("3. Riwayat Pembayaran");
            System.out.println("4. Pengembalian Motor");
            System.out.println("5. Lihat Stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    prosesRental();
                    break;
                case 2:
                    tampilkanAktif();
                    break;
                case 3:
                    tampilkanRiwayat();
                    break;
                case 4:
                    pengembalian();
                    break;
                case 5:
                    tampilkanMotor();
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (menu != 0);

        input.close();
    }
}
