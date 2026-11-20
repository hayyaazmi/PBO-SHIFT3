package pertemuan7;
import java.util.Scanner;

class Mahasiswa{
    String nama, npm, kelas;
    
    void setData(String nama, String npm, String kelas){
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }
    
    void tampil(){
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}
public class Nomor7_TampilData {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Mahasiswa m1 = new Mahasiswa();
        
        System.out.print("Masukkan Nama  : ");
        String nama = s.nextLine();
        System.out.print("Masukkan NPM   : ");
        String npm = s.nextLine();
        System.out.print("Masukkan Kelas : ");
        String kelas = s.nextLine();
        
        m1.setData(nama, npm, kelas);
        
        System.out.println("\nDATA MAHASISWA");
        m1.tampil();
    }
}
