//SOAL NOMOR 4
package pertemuan5;
import java.util.Scanner;

public class JumlahGanjil {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DataGanjil dg = new DataGanjil();
        
        System.out.print("Masukkan Banyak Angka : ");
        dg.n = s.nextInt();
        
        System.out.println("");
        dg.jumlahGanjil();
    }
}

class DataGanjil{
    int n, bil = 1, total = 0;
    
    void jumlahGanjil(){
        for(int i = 0; i < n; i++){
            System.out.print(bil + " ");
            total += bil;
            bil += 2;
        }
        System.out.println();
        System.out.println("Total Penjumlahan : " + total);
    }   
}