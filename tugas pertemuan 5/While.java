//SOAL NOMOR 7
package pertemuan5;

public class While {
    public static void main(String[] args) {
        DataWhile dw = new DataWhile();
        
        System.out.println("i++");
        dw.while1();
        
        System.out.println("\n++i");
        dw.while2();
    }
}

class DataWhile{
    void while1(){
        int i = 1;
        while(i <= 10){
            System.out.print(i++ + " ");
        }
        System.out.println("\nNilai Akhir i : " + i);
    }
    
    void while2(){
        int i = 1;
        while(i <= 10){
            System.out.print(++i + " ");
        }
        System.out.println("\nNilai Akhir i : " + i);
    }
}
