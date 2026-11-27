package pertemuan8;

class Pangkat{
    int n2, eksponen;

    public Pangkat(int n2, int eksponen) {
        this.n2 = n2;
        this.eksponen = eksponen;
    }

    long hitungPangkat(){
        long hasil = 1;
        for (int i = 0; i < eksponen; i++) {
            hasil *= n2;
        }
        return hasil;
    }
}

public class Nomor2_NilaiBerpangkat {
    public static void main(String[] args) {
        Pangkat p = new Pangkat(2, 5);
        System.out.println("Hasil " + p.n2 + "^" + p.eksponen + " : " + p.hitungPangkat());
    }
}
