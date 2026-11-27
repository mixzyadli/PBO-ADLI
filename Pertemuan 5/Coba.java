
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Coba {

    // PERTEMUAN 5: ENCAPSULATION
    private String nama, ktp, hp, motor;
    private int lama;
    private double harga;

    public void setNama(String nama) { this.nama = nama; }
    public String getNama() { return nama; }

    public void setKTP(String ktp) { this.ktp = ktp; }
    public String getKTP() { return ktp; }

    public void setHP(String hp) { this.hp = hp; }
    public String getHP() { return hp; }

    public void setMotor(String motor) { this.motor = motor; }
    public String getMotor() { return motor; }

    public void setLama(int lama) { this.lama = lama; }
    public int getLama() { return lama; }

    public void setHarga(double harga) { this.harga = harga; }
    public double getHarga() { return harga; }

    static Scanner in = new Scanner(System.in);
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
    static ArrayList<String> riwayat = new ArrayList<>();
    static ArrayList<String> aktif = new ArrayList<>();
    static int id = 1;

    static String waktu() {
        return LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public static void main(String[] args) {
        int menu;

        do {
            System.out.println("\n===== RENTAL MOTOR =====");
            System.out.println("1. Rental Motor");
            System.out.println("2. Rental Aktif");
            System.out.println("3. Riwayat Pembayaran");
            System.out.println("4. Pengembalian Motor");
            System.out.println("5. Lihat Stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = Integer.parseInt(in.nextLine());

            switch (menu) {
                case 1:
                    RentalMotor r = new RentalMotor();

                    System.out.print("Nama penyewa: ");
                    r.setNama(in.nextLine());

                    System.out.print("Nomor KTP: ");
                    r.setKTP(in.nextLine());

                    System.out.print("Nomor HP: ");
                    r.setHP(in.nextLine());

                    System.out.println("\n===== DAFTAR MOTOR =====");
                    for (int i = 0; i < motorList.length; i++)
                        System.out.println((i + 1) + ". " + motorList[i]
                            + " - Rp" + hargaList[i]
                            + "/hari | Stok: " + stok[i]);

                    System.out.print("Pilih motor (1-8): ");
                    int p = Integer.parseInt(in.nextLine());

                    if (p < 1 || p > 8 || stok[p - 1] <= 0) {
                        System.out.println("Pilihan salah atau stok habis!");
                        break;
                    }

                    r.setMotor(motorList[p - 1]);
                    r.setHarga(hargaList[p - 1]);

                    System.out.print("Lama sewa (hari): ");
                    r.setLama(Integer.parseInt(in.nextLine()));

                    if (r.getLama() <= 0) {
                        System.out.println("Minimal sewa 1 hari!");
                        break;
                    }

                    double total = r.getHarga() * r.getLama();
                    double diskon = total >= 300000 ? total * 0.1 : 0;
                    double bayar = total - diskon;

                    System.out.println("Total: Rp" + total);
                    System.out.println("Diskon: Rp" + diskon);
                    System.out.println("Total bayar: Rp" + bayar);
                    System.out.println("1. Tunai  2. Transfer  3. QRIS");
                    System.out.print("Metode pembayaran: ");
                    int metode = Integer.parseInt(in.nextLine());

                    if (metode < 1 || metode > 3) {
                        System.out.println("Metode tidak tersedia!");
                        break;
                    }

                    String pembayaran = metode == 1 ? "Tunai"
                        : metode == 2 ? "Transfer" : "QRIS";

                    String data = "ID: " + id + " | Nama: " + r.getNama()
                        + " | KTP: " + r.getKTP()
                        + " | HP: " + r.getHP()
                        + " | Motor: " + r.getMotor()
                        + " | Lama: " + r.getLama() + " hari"
                        + " | Bayar: Rp" + bayar
                        + " | Metode: " + pembayaran
                        + " | Waktu: " + waktu();

                    riwayat.add(data);
                    aktif.add(id + " | " + r.getNama()
                        + " | " + r.getMotor());

                    stok[p - 1]--;
                    System.out.println("\nRental berhasil!");
                    System.out.println(data);
                    System.out.println("Stok tersisa: " + stok[p - 1]);
                    id++;
                    break;

                case 2:
                    System.out.println("\n===== RENTAL AKTIF =====");
                    if (aktif.isEmpty())
                        System.out.println("Tidak ada rental aktif.");
                    else
                        for (String a : aktif) System.out.println(a);
                    break;

                case 3:
                    System.out.println("\n===== RIWAYAT PEMBAYARAN =====");
                    if (riwayat.isEmpty())
                        System.out.println("Belum ada transaksi.");
                    else
                        for (String d : riwayat) System.out.println(d);
                    break;

                case 4:
                    System.out.print("Masukkan ID transaksi: ");
                    String cari = in.nextLine();
                    boolean ketemu = false;

                    for (int i = 0; i < aktif.size(); i++) {
                        if (aktif.get(i).startsWith(cari + " | ")) {
                            String[] bagian = aktif.get(i).split(" \\| ");
                            for (int j = 0; j < motorList.length; j++)
                                if (motorList[j].equals(bagian[2]))
                                    stok[j]++;

                            aktif.remove(i);
                            System.out.println("Motor berhasil dikembalikan!");
                            System.out.println("Waktu kembali: " + waktu());
                            ketemu = true;
                            break;
                        }
                    }

                    if (!ketemu)
                        System.out.println("ID tidak ditemukan.");
                    break;

                case 5:
                    for (int i = 0; i < motorList.length; i++)
                        System.out.println(motorList[i] + ": " + stok[i]
                            + " unit");
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan Rental Motor!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
            }

        } while (menu != 0);

        in.close();
    }
}
