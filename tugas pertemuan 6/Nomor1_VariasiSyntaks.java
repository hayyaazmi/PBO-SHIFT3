package pertemuan6;

public class Nomor1_VariasiSyntaks {
    public static void main(String[] args) {
        DataVariasi dv = new DataVariasi();
        
        System.out.println("Variasi 1: Tampil Umur");
        dv.tampilUmur();
        
        System.out.println("\nVariasi 2: Tampil Nilai");
        dv.nilai[0] = 95;
        dv.nilai[1] = 67;
        dv.nilai[2] = 11;
        dv.nilai[3] = 35;
        dv.nilai[4] = 87;
        dv.tampilNilai();
        
        System.out.println("\nVariasi 3: Tampil Angka");
        dv.tampilAngka();
    }
}

class DataVariasi{
    //variasi syntaks ke 1
    int[] umur = {18, 45, 37, 8, 99, 5, 11};
    
    //variasi syntaks ke 2
    int nilai[] = new int[5];
        
    //variasi syntaks ke 3
    int[] angka = new int[]{67, 13, 81, 8};
    
    void tampilUmur(){
        for(int i = 0; i < umur.length; i++){
            System.out.println("Umur : " + umur[i] + " ");
        }
    }
    
    void tampilNilai(){
        for(int i = 0; i < nilai.length; i++){
            System.out.println("Nilai : " + nilai[i] + " ");
        }
    }
    
    void tampilAngka(){
        for(int i = 0; i < angka.length; i++){
            System.out.println("Angka : " + angka[i] + " ");
        }
    }
}
