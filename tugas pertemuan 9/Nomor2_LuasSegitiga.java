package pertemuan9;

class Segitiga{
    protected double alas;
    protected double tinggi;

    public Segitiga(double alas, double tinggi){
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class LuasSegitiga extends Segitiga{
    public LuasSegitiga(double alas, double tinggi){
        super(alas, tinggi);
    }
    
    double hitungLuas(){
        return 0.5*alas*tinggi;
    }
    
    void tampil(){
        System.out.println("Alas          : " + this.alas);
        System.out.println("Tinggi        : " + this.tinggi);
        System.out.println("Luas Segitiga : " + this.hitungLuas());
    }
}
public class Nomor2_LuasSegitiga {
    public static void main(String[] args) {
        LuasSegitiga s = new LuasSegitiga(6, 10);
        s.tampil();
    }
}
