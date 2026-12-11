package pertemuan10;

class Bentuk {
    double hitungLuas(){
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    int p, l;

    public PersegiPanjang(int p, int l) {
        this.p = p;
        this.l = l;
    }
    
    @Override
    double hitungLuas(){
        return p * l;
    }
}

class BujurSangkar extends Bentuk {
    int s;

    public BujurSangkar(int s) {
        this.s = s;
    }
    
    @Override
    double hitungLuas(){
        return s * s;
    }
}

class Segitiga extends Bentuk {
    int a, t;

    public Segitiga(int a, int t) {
        this.a = a;
        this.t = t;
    }
    
    @Override
    double hitungLuas(){
        return 0.5 * a * t;
    }
}

class Lingkaran extends Bentuk {
    int r;

    public Lingkaran(int r) {
        this.r = r;
    }
    
    @Override
    double hitungLuas(){
        return 3.14 * r * r;
    }
}

public class Nomor1_Polimorfisme {
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang(8, 4);
        BujurSangkar bs = new BujurSangkar(7);
        Segitiga s = new Segitiga(6, 10);
        Lingkaran l = new Lingkaran(5);
        
        System.out.println("Luas Persegi Panjang : " + pp.hitungLuas());
        System.out.println("Luas Bujur Sangkar   : " + bs.hitungLuas());
        System.out.println("Luas Segitiga        : " + s.hitungLuas());
        System.out.println("Luas Lingkaran       : " + l.hitungLuas());
    }
}
