package pertemuan8;

class Faktorial{
    int n;

    Faktorial(int n) {
        this.n = n;
    }
    
    long hitungFaktorial(){
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Nomor1_NilaiFaktorial {
    public static void main(String[] args) {
        Faktorial f = new Faktorial(5);       
        System.out.println("Hasil " + f.n + "! : " + f.hitungFaktorial());
    }
}
