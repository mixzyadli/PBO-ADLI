class Person {
    String nama;
    int umur;

    Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur + " tahun");
    }
}

class Student extends Person {
    String jurusan;

    Student(String nama, int umur, String jurusan) {
        super(nama, umur);
        this.jurusan = jurusan;
    }

    void tampilkanJurusan() {
        System.out.println("Jurusan: " + jurusan);
    }
}

class Teacher extends Person {
    String pelajaran;

    Teacher(String nama, int umur, String pelajaran) {
        super(nama, umur);
        this.pelajaran = pelajaran;
    }

    void tampilkanPelajaran() {
        System.out.println("Mata Pelajaran: " + pelajaran);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Adli", 19, "Informatika");
        Teacher t = new Teacher("Pak Ahmad", 35, "Pemrograman");

        System.out.println("=== Mahasiswa ===");
        s.tampilkanData();
        s.tampilkanJurusan();

        System.out.println("\n=== Guru ===");
        t.tampilkanData();
        t.tampilkanPelajaran();
    }
}
