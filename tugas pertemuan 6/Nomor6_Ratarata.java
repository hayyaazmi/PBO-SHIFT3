package pertemuan6;
import java.util.Scanner;

public class Nomor6_Ratarata {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DataRata dr = new DataRata();
        
        dr.jumBilangan(s);
        dr.nilaiArr(s);
        dr.hitungRata();
        dr.tampil();
    }
}

class DataRata{
    int n;
    double[] data;
    double rata, total = 0;
    
    void jumBilangan(Scanner s){
        while(true){
            try{
                System.out.print("Masukkan Jumlah Bilangan : ");
                n = s.nextInt();
                if(n <= 0){
                    System.out.println("Tidak Valid");
                    continue;
                }
                data = new double[n];
                break;
            } catch (Exception e){
                System.err.println("Error: Masukkan Angka yang Valid");
                s.next();
            }
        }
    }
    
    void nilaiArr(Scanner s){
        System.out.println("\nMasukkan Nilai Bilangan : ");
        for(int i = 0; i < n; i++) {
            while(true){
                try{
                    System.out.print("Data Ke-" + (i + 1) + " : ");
                    data[i] = s.nextDouble();
                    break;
                } catch(Exception e){
                    System.err.println("Error: Input Harus Berupa Bilangan. Coba Lagi..");
                    s.next();
                }
            }
        }
    }
    
    void hitungRata(){
        for(int i = 0; i < n; i++) {
            total += data[i];
        }
        rata = total / n;
    }
    
    void tampil(){
        System.out.println("\nJumlah    : " + total);
        System.out.println("Rata-Rata : " + rata);
    }
}