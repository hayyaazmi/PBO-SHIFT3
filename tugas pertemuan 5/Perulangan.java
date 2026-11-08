//SOAL NOMOR 6
package pertemuan5;

public class Perulangan {
    public static void main(String[] args) {
        DataPerulangan dp = new DataPerulangan();
        dp.sebelas();
    }
}

class DataPerulangan{
    int i;
    
    void sebelas(){
        for(i = 0; i < 10; i++){
            if(i < 2){
                System.out.println(11);
            } 
        }
    }
}
