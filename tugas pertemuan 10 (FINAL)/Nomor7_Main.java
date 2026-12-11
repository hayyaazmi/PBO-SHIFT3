package pertemuan10;

class Kendaraan {
    String model;

    public Kendaraan(String model) {
        this.model = model;
    }
    
    void informasi(){
        System.out.println("Model Kendaraan : " + model);
    }
}

class Mobil extends Kendaraan{
    String nama, jenis;

    public Mobil(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    
    @Override
    void informasi(){
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

class Pesawat extends Kendaraan{
    String nama, jenis;

    public Pesawat(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    
    @Override
    void informasi(){
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

class KapalLawd extends Kendaraan{
    String nama, jenis;

    public KapalLawd(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    
    @Override
    void informasi(){
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}


public class Nomor7_Main {
    public static void main(String[] args) {
        Mobil m = new Mobil("Meklern nich,,", "McLaren GT", "Supercars");
        Pesawat p = new Pesawat("Sukhoi Su-27/Su-30", "Su-27UB", "Pesawad Tempur");
        KapalLawd kl = new KapalLawd("Budiono Siregar", "BS-SS7", "Kapal Laut Legenda");
        
        m.informasi();
        System.out.println();
        p.informasi();
        System.out.println();
        kl.informasi();
    }
}
