package pertemuan6;

public class Nomor9_TampilArray {
    public static void main(String[] args) {
        DataArr da = new DataArr();
        
        System.out.println("Menampilkan Perulangan Menggunakan For");
        da.tampilFor();
        
        System.out.println("\n\nMenampilkan Perulangan Menggunakan While");
        da.tampilWhile();
    }
}

class DataArr{
    int[] age = {12, 4, 5, 2, 6};
    
    //menampilkan menggunakan perulangan for
    void tampilFor(){
        System.out.print("Umur : ");
        for(int i = 0; i < age.length; i++){
            System.out.print(age[i] + " ");
        }
    }
    
    //menampilkan menggunakan perulangan while
    void tampilWhile(){
        System.out.print("Umur : ");
        int i = 0;
        while(i < age.length){
            System.out.print(age[i] + " ");
            i++;
        }
        System.out.println();
    }
    
    //menampilkan menggunakan foreach(opsional)
//    void tampilForEach(){
//        System.out.print("Umur : ");
//        for(int i : age){
//            System.out.print(i + " ");
//        }
//    }
}
