package pertemuan8;

class Biner{
    int n3;

    public Biner(int n3) {
        this.n3 = n3;
    }
    
    String konversiBiner(){
        String hasil = "";
        if(n3 < 0){
            return "Tidak Valid";
        } else if(n3 == 0){
            return "0";
        } else{
            int sisa = n3;
            while(sisa > 0){
                hasil = (sisa % 2) + hasil;
                sisa = sisa / 2;
            }
        }
        return hasil;
    }
}

public class Nomor3_KonversiBiner {
    public static void main(String[] args) {
        Biner b = new Biner(12);
        System.out.println("Biner dari " + b.n3 + " : " + b.konversiBiner());
    }
}
