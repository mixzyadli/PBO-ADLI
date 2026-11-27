
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

class RentalMotor {

    // SESI 2: VARIABLE DAN ACCESS MODIFIER
    private String nama, ktp, hp, motor;
    private int lama;
    private double harga;

    protected String kategori;

    // SESI 6: CONSTRUCTOR
    public RentalMotor() {
        kategori = "Motor";
    }

    public RentalMotor(String nama, String ktp, String hp) {
        this.nama = nama;
        this.ktp = ktp;
        this.hp = hp;
        this.kategori = "Motor";
    }

    // SESI 5: SETTER DAN GETTER
    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setKTP(String ktp) {
        this.ktp = ktp;
    }

    public String getKTP() {
        return ktp;
    }

    public void setHP(String hp) {
        this.hp = hp;
    }

    public String getHP() {
        return hp;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public String getMotor() {
        return motor;
    }

    public void setLama(int lama) {
        this.lama = lama;
    }

    public int getLama() {
        return lama;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public double getHarga() {
        return harga;
    }

    // SESI 2: ARRAY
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

    // SESI 4: METHOD
    static double hitungTotal(int hari, double harga) {
        return hari * harga;
    }

    static double hitungDiskon(double total) {
        if (total >= 300000) {
            return total * 0.10;
        } else {
            return 0;
        }
    }

    static String waktuSekarang() {
        return LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
        );
    }

    // SESI 2-3: METHOD DAN FOR
    static void tampilkanMotor() {
        System.out.println("\n===== DAFTAR MOTOR =====");

        for (int i = 0; i < motorList.length; i++) {
            System.out.println((i + 1) + ". " + motorList[i]
                + " - Rp" + hargaList[i]
                + "/hari | Stok: " + stok[i]);
        }
    }

    // SESI 6: PROSES RENTAL
    static void prosesRental() {
        System.out.print("Nama penyewa: ");
        String nama = input.nextLine();

        System.out.print("Nomor KTP: ");
        String ktp = input.nextLine();

        System.out.print("Nomor HP: ");
        String hp = input.nextLine();

        RentalMotor r = new RentalMotor(nama, ktp, hp);

        tampilkanMotor();

        System.out.print("Pilih motor (1-8): ");
        int pilih = input.nextInt();
        input.nextLine();

        // SESI 3: IF-ELSE
        if (pilih < 1 || pilih > 8) {
            System.out.println("Pilihan motor tidak tersedia!");
            return;
        }

        int index = pilih - 1;

        if (stok[index] <= 0) {
            System.out.println("Stok motor habis!");
            return;
        }

        r.setMotor(motorList[index]);
        r.setHarga(hargaList[index]);

        System.out.print("Lama sewa (hari): ");
        r.setLama(input.nextInt());
        input.nextLine();

        if (r.getLama() <= 0) {
            System.out.println("Minimal sewa 1 hari!");
            return;
        }

        // SESI 4: PERHITUNGAN
        double total = hitungTotal(r.getLama(), r.getHarga());
        double diskon = hitungDiskon(total);
        double bayar = total - diskon;

        System.out.println("\n===== PEMBAYARAN =====");
        System.out.println("Total awal : Rp" + total);
        System.out.println("Diskon     : Rp" + diskon);
        System.out.println("Total bayar: Rp" + bayar);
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

        // SESI 3: IF-ELSE
        String pembayaran;

        if (metode == 1) {
            pembayaran = "Tunai";
        } else if (metode == 2) {
            pembayaran = "Transfer";
        } else {
            pembayaran = "QRIS";
        }

        // SESI 5: GETTER
        String data = "ID: " + nomorID
            + " | Nama: " + r.getNama()
            + " | KTP: " + r.getKTP()
            + " | HP: " + r.getHP()
            + " | Motor: " + r.getMotor()
            + " | Lama: " + r.getLama() + " hari"
            + " | Bayar: Rp" + bayar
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

    // SESI 3: IF-ELSE DAN FOR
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

    // SESI 3: IF-ELSE DAN FOR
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

    // SESI 6: PENGEMBALIAN MOTOR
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

    static void simulasiMemoryManagement() {
        MemoryManagement.simulasiMemoryManagement();
    }

    // MAIN METHOD
    public static void main(String[] args) {
        int menu;

        do {
            System.out.println("\n===== SISTEM RENTAL MOTOR =====");
            System.out.println("1. Rental Motor");
            System.out.println("2. Rental Aktif");
            System.out.println("3. Riwayat Pembayaran");
            System.out.println("4. Pengembalian Motor");
            System.out.println("5. Lihat Stok");
            System.out.println("6. Memory Management");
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
                case 6:
                    simulasiMemoryManagement();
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
