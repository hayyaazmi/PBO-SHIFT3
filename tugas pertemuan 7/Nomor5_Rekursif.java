package pertemuan7;
import java.util.Scanner;

class Rekursif{
    int faktorial(int n){
        if(n <= 1){
            return 1;
        } else{
            return n * faktorial(n - 1); //rekursif
        }
    }
}
public class Nomor5_Rekursif {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Rekursif r1 = new Rekursif();
        
        System.out.print("Masukkan Angka : ");
        int angka = s.nextInt();
        System.out.println("Hasil " + angka + "! : " + r1.faktorial(angka));
    }
}
