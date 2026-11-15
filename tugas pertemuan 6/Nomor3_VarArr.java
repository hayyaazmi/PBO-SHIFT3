package pertemuan6;

import java.util.Scanner;

public class Nomor3_VarArr {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DataArray da = new DataArray();
 
        da.isiData(s);
        System.out.println("\n1. Nilai Terbesar dan Terkecil");
        da.minMax();
        
        System.out.println("\n2. Jumlah dan Rata-rata");
        da.sumAvg();
        
        System.out.println("\n3. Jumlah Berdasarkan Index");
        da.jumIndex();
        
        System.out.print("\nMasukkan digit terakhir NPM : ");
        int digitNpm = s.nextInt();
        da.cekHasil(digitNpm);
        
        System.out.println("\n4. Hasil Urut");
        da.urut();
    }
}

class DataArray{
    int[] data;
    int jmlGanjil = 0, jmlGenap = 0;
    
    //a. memasukkan jumlah elemen array & b. memasukkan nilai elemen
    void isiData(Scanner s){
        System.out.print("Masukkan Jumlah Elemen Array : ");
        int n = s.nextInt();
        data = new int[n];
        
        for(int i = 0; i < data.length; i++) {
            System.out.print("Elemen Ke-" + (i + 1) + " / (index " + i  + ") : ");
            data[i] = s.nextInt();
        }
    }
    
    //c. nilai terbesar dan terkecil dengan posisi index nya
    void minMax(){
        int max = data[0], min = data[0];
        int indexMax = 0, indexMin = 0;
        
        for(int i = 0; i < data.length; i++) {
            if(data[i] > max){
                max = data[i];
                indexMax = i;
            } 
            if(data[i] < min){
                min = data[i];
                indexMin = i;
            }
        }
        System.out.println("Nilai Terbesar : " + max + " Terletak pada Index " + indexMax);
        System.out.println("Nilai Terkecil : " + min + " Terletak pada Index " + indexMin);
    }
    
    //d. Jumlah semua data array dan cari rata-rata
    void sumAvg(){
        int jumlah = 0;
        for(int i = 0; i < data.length; i++) {
            jumlah += data[i];
        }
        System.out.println("Jumlah    : " + jumlah);
        System.out.println("Rata-rata : " + (double) jumlah/data.length);
    }
    
    //e. jumlah elemen yang berindeks ganjil & f. berindeks genap
    void jumIndex(){
        for(int i = 0; i < data.length; i++) {
            if(i % 2 != 0){
                jmlGanjil += data[i];
            } else{
                jmlGenap += data[i];
            }
        }
        System.out.println("Jumlah Elemen dengan Index Ganjil : " + jmlGanjil);
        System.out.println("Jumlah Elemen dengan Index Genap  : " + jmlGenap);
    }
    
    //g. cek hasil penjumlahan dari langkah e atau f
    void cekHasil(int digit){
        int hasil;
        if(digit % 2 == 0){
            hasil = jmlGanjil;
            System.out.println("NPM genap, memakai langkah e (indeks ganjil) = " + hasil);
        } else{
            hasil = jmlGenap;
            System.out.println("NPM ganjil, memakai langkah f (indeks genap) = " + hasil);
        }
         if (hasil % 2 == 0) {
            System.out.println("Hasil penjumlahan bernilai genap");
        } else {
            System.out.println("Hasil penjumlahan bernilai ganjil");
        }
    }
    
    void urut(){
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
        System.out.print("Array setelah diurutkan : ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}
