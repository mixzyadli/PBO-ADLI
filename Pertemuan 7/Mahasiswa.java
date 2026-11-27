public class Mahasiswa {
    private String nim, nama;
    private double nilaiTugas, nilaiUTS, nilaiUAS;

    
    Mahasiswa(String nim, String nama, double tugas,
              double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        setnilaiTugas(tugas);
        setnilaiUTS(uts);
        setnilaiUAS(uas);
    }

    void setnilaiTugas(double nilai) {
        if (nilai >= 0 && nilai <= 100);
        nilaiTugas = nilai;
    }

    void setnilaiUTS(double nilai) {
        if (nilai >= 0 && nilai <= 100);
        nilaiUTS = nilai;
    }

    void setnilaiUAS(double nilai) {
        if (nilai >= 0 && nilai <=100);
        nilaiUAS = nilai;
    }

    double getnilaiTugas(){
       return nilaiTugas;
    }

    double getnilaiUTS(){
        return nilaiUTS;
    }

    double getnilaiUAS(){
        return nilaiUAS;
    }

    double hitungNilaiAkhir(){
        return nilaiTugas * 0.3 + nilaiUTS * 0.3
         + nilaiUAS * 0.4;
    }

     String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60)
            return "LULUS";
        else
            return "TIDAK LULUS";
    }

    void tampilkaninfo() {
        System.out.println("===== HASIL PENILAIAN MAHASISWA =====");
        System.out.println("NIM: " + nim);
        System.out.println("Nama: " + nama);
        System.out.println("Nilai Tugas: " + nilaiTugas);
        System.out.println("Nilai UTS: " + nilaiUTS);
        System.out.println("Nilai UAS: " + nilaiUAS);
        System.out.println();
        System.out.printf("Nilai Akhir: %.2f%n", hitungNilaiAkhir());
        System.out.println("Status: " + tentukanStatus());

    }

     public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa(
                "20250801075", "M Adli Nur Aziz", 30, 45, 60);
        mhs.tampilkaninfo();
    }
} 