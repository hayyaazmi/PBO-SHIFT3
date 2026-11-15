package pertemuan6;
import java.util.Scanner;

public class Nomor5_PenjumlahanMatriks {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DataMatriks dm = new DataMatriks();
        
        dm.ukuranMatriks(s);
        dm.nilaiMatriks(s);
        dm.hasilJumlah();
        dm.tampil();
    }
}

class DataMatriks{
    int baris, kolom;
    int[][] a, b, hasil;
    
    void ukuranMatriks(Scanner s){
        System.out.print("Masukkan Jumlah Baris : ");
        baris = s.nextInt();
        System.out.print("Masukkan Jumlah Kolom : ");
        kolom = s.nextInt();
        
        a = new int[baris][kolom];
        b = new int[baris][kolom];
        hasil = new int[baris][kolom];
    }
    
    void nilaiMatriks(Scanner s){
        System.out.println("\nMasukkan Nilai Matriks A : ");
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                System.out.print("A[" + i + "][" + j + "] : ");
                a[i][j] = s.nextInt();
            }
        }
        
        System.out.println("\nMasukkan Nilai Matriks B : ");
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                System.out.print("B[" + i + "][" + j + "] : ");
                b[i][j] = s.nextInt();
            }
        }
    }
    
    void hasilJumlah(){
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
    }
    
    void tampil(){
        System.out.println("\nHasil A + B : ");
        for(int i = 0; i < baris; i++) {
            for(int j = 0; j < kolom; j++) {
                System.out.print(hasil[i][j] + " ");
            }
            System.out.println();
        }
    }
}
