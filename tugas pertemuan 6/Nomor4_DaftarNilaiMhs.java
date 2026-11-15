package pertemuan6;
import java.util.Scanner;

public class Nomor4_DaftarNilaiMhs {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DataMhs dm = new DataMhs();
        
        dm.daftarMhs(s);
        dm.tampil();
    }
}

class DataMhs{
    int n;
    int[] nilai;
    String[] nama;
    String[] status;
    
    void daftarMhs(Scanner s){
        System.out.print("Masukkan Jumlah Mahasiswa : ");
        n = s.nextInt();
        s.nextLine();

        nama = new String[n];
        nilai = new int[n];
        status = new String[n];
        
        for(int i = 0; i < n; i++){
            System.out.println("\nMahasiswa Ke-" + (i + 1) + " : ");
            System.out.print("Masukkan Nama Mahasiswa  : ");
            nama[i] = s.nextLine();
            System.out.print("Masukkan Nilai Mahasiswa : ");
            nilai[i] = s.nextInt();
            s.nextLine();
            
            if(nilai[i] < 0 || nilai[i] > 100 ){
                status[i] = "Tidak Valid";
            } else if(nilai[i] <= 50){
                status[i] = "Tidak Lulus";
            } else{
                status[i] = "Lulus";
            } 
        }
    }
    
    void tampil(){
        System.out.println("\n            Daftar Nilai Mahasiswa");
        System.out.println("----------------------------------------------");
        System.out.printf("%-4s %-15s %-8s %-10s%n", "No", "Nama", "Nilai", "Status");
        System.out.println("----------------------------------------------");
        for(int i = 0; i < nama.length; i++){
            System.out.printf("%-4d %-15s %-8d %-10s%n", (i + 1), nama[i], nilai[i], status[i]);
        }
        System.out.println("----------------------------------------------");
    }
}
