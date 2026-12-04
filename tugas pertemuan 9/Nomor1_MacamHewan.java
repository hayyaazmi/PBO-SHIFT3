package pertemuan9;

class MacamHewan{
    String kaki;

    public MacamHewan(String kaki){
        this.kaki = kaki;
    }
    
    void info(){
        System.out.println("- hewan berkaki " + this.kaki);
    }
}

class ContohHewan extends MacamHewan{
    String contoh;
    
    public ContohHewan(String kaki, String contoh){
        super(kaki);
        this.contoh = contoh;
    }
    
    void infoKaki(){
        super.info();
    }
    
    @Override
    void info(){
        System.out.println("- hewan berkaki " + this.kaki + " : " + this.contoh);
    }
}

public class Nomor1_MacamHewan {
    public static void main(String[] args) {
        ContohHewan h1 = new ContohHewan("dua", "kangguru, ayam, bebek, dll");
        ContohHewan h2 = new ContohHewan("enam", "capung, nyamuk, kupu-kupu, dll");
        ContohHewan h3 = new ContohHewan("empat", "kucing, anjing, kuda, dll");
        ContohHewan h4 = new ContohHewan("delapan", "kepiting, belalang, laba-laba, dll");
        
        System.out.println("Macam-macam hewan:");
        h1.infoKaki();
        h2.infoKaki();
        h3.infoKaki();
        h4.infoKaki();
        
        System.out.println("Contoh hewan:");
        h1.info();
        h2.info();
        h3.info();
        h4.info();
    }
}
