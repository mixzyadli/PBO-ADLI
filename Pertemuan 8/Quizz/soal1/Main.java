
class Employee {
    String nama;
    double gaji;

    Employee(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    void tampilkanData() {
        System.out.println("Nama Karyawan: " + nama);
        System.out.println("Gaji: Rp" + gaji);
    }
}

class Manager extends Employee {
    String departemen;

    Manager(String nama, double gaji, String departemen) {
        super(nama, gaji);
        this.departemen = departemen;
    }

    void tampilkanDepartemen() {
        System.out.println("Departemen: " + departemen);
    }
}

class Programmer extends Employee {
    String bahasa;

    Programmer(String nama, double gaji, String bahasa) {
        super(nama, gaji);
        this.bahasa = bahasa;
    }

    void tampilkanBahasa() {
        System.out.println("Bahasa: " + bahasa);
    }
}

public class Main {
    public static void main(String[] args) {
        Manager m = new Manager("Gilang", 7000000, "IT");
        Programmer p = new Programmer("Adli", 6000000, "Java");

        System.out.println("=== Manager ===");
        m.tampilkanData();
        m.tampilkanDepartemen();

        System.out.println("\n=== Programmer ===");
        p.tampilkanData();
        p.tampilkanBahasa();
    }
}
