//SOAL NOMOR 8
package pertemuan5;

public class ForEach {
    public static void main(String[] args) {
        DataFor df = new DataFor();
        
        System.out.print("Nilai : ");
        df.perulangan();
    }
}

class DataFor{
    void perulangan(){
        int[] nilai = {90, 67, 114, 81, 18, 8};
        
        for(int n : nilai){
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
