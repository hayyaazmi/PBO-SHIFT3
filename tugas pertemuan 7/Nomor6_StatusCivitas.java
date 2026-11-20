package pertemuan7;

class Dosen{
    String nama, status;
    
    Dosen(String nama, String status){
        this.nama = nama;
        this.status = status;
    }
}

class Mhs{
    String nama, status;

    Mhs(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }
}

class Staff{
    String nama, status;

    Staff(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }
}

class Civitas{
    void tampil(Dosen d, Mhs m, Staff s){
        System.out.println(d.nama + " Merupakan " + d.status + " Bagian dari Civitas Akademika Fakultas Teknik");
        System.out.println(m.nama + " Merupakan " + m.status + " Bagian dari Civitas Akademika Fakultas Teknik");
        System.out.println(s.nama + " Merupakan " + s.status + " Bagian dari Civitas Akademika Fakultas Teknik");
    }
}

public class Nomor6_StatusCivitas {
    public static void main(String[] args) {
        Dosen d1 = new Dosen("Dr. Dean", "Dosen");
        Mhs m1 = new Mhs("Hayya", "Mahasiswa");
        Staff s1 = new Staff("Jean", "Staff");
        Civitas c1 = new Civitas();
        
        c1.tampil(d1, m1, s1);
    }
}
