//SOAL NOMOR 2
package pertemuan5;
import java.util.Scanner;

public class Penjumlahan {
    public static void main(String[] args) {
        DataJumlah d = new DataJumlah();
        
        System.out.print("Masukkan Jumlah Bilangan : ");
        d.n = d.s.nextInt();
        
        System.out.println("");
        d.hitung();
    }
}

class DataJumlah {
    Scanner s = new Scanner(System.in);
    int n, bil, total = 0;
    double rata;
    
    void hitung(){
        for(int i = 0; i < n; i++){
            System.out.print("Masukkan Bilangan Ke-" + (i + 1) + " : ");
            bil = s.nextInt();
            total += bil;
        }
        rata = total / n;
        
        System.out.println("\nTotal Jumlah Bilangan : " + total);
        System.out.println("Rata-rata : " + rata);
    }
}
