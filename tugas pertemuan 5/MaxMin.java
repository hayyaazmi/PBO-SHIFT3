//SOAL NOMOR 1
package pertemuan5;
import java.util.Scanner;

public class MaxMin {
    public static void main(String[] args) {
        DataBil m = new DataBil();
        
        System.out.print("Masukkan Banyak Bilangan : ");
        m.angka = m.s.nextInt();
        
        System.out.println("");
        m.angkaMaxMin();
    }
}

class DataBil {
    Scanner s = new Scanner(System.in);
    int angka, bil, max = 0, min = 0;
    
    void angkaMaxMin(){
        for(int i = 0; i < angka; i++){
            System.out.print("Masukkan Bilangan Ke-" + (i + 1) + " : ");
            bil = s.nextInt();
            
            if(i == 0){
                max = bil;
                min = bil;
            } else{
                if(bil > max){
                    max = bil;
                } 
                if(bil < min){
                    min = bil;
                }
            }
        }
        System.out.println("\nBilangan Terbesar : " + max);
        System.out.println("Bilangan Terkecil : " + min);
    }
}