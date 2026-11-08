//SOAL NOMOR 5
package pertemuan5;

public class Triangle {
    public static void main(String[] args) {
        DataTriangle dt = new DataTriangle();
        
        System.out.println("HALF TRIANGLE");
        dt.halfTriangle();
        
        System.out.println("\nFULL TRIANGLE");
        dt.fullTriangle();
    }
}

class DataTriangle{
    void halfTriangle() {
        for (int i = 1; i <= 5; i++){
            for (int j = 1; j <= 5 - i; j++){
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    void fullTriangle() {
        for (int i = 1; i <= 3; i++){
            for (int j = 1; j <= 3 - i; j++){
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 3 - 1; i >= 1; i--){
            for (int j = 1; j <= 3 - i; j++){
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
