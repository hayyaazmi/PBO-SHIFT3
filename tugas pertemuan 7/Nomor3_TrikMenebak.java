package pertemuan7;
import java.util.Scanner;

class TebakLahir{
    int hasil;
    
    void hitung(int bulan, int tanggal){
        hasil = (bulan * 2 + 5) * 50 + tanggal - 250;
    }
    
    void tampil(){
        System.out.println("\nHasil Akhir : " + hasil);
    }
}
public class Nomor3_TrikMenebak {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        TebakLahir t1 = new TebakLahir();
        
        System.out.print("Masukkan Bulan Lahir   : ");
        int bulan = s.nextInt();
        System.out.print("Masukkan Tanggal Lahir : ");
        int tanggal = s.nextInt();
        
        t1.hitung(bulan, tanggal);
        t1.tampil();
    }
}
