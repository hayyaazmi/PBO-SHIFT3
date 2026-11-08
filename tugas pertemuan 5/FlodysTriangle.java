//SOAL NOMOR 3
package pertemuan5;
import java.util.Scanner;

public class FlodysTriangle {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DataFloyd df = new DataFloyd();
        
        System.out.print("Masukkan Banyak Baris : ");
        df.n = s.nextInt();
        
        System.out.println("");
        df.segitiga();
    }
}

class DataFloyd{
    int n, angka = 1;
    
    void segitiga(){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(angka + " ");
                angka++;
            }
            System.out.println();
        }
    }
}
