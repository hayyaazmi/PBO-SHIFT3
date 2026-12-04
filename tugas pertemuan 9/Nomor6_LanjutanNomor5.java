package pertemuan9;

class Produk2{
    String judul, penulis;

    public Produk2(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    
    void getInfoProduk(){
        System.out.println("Produk");
        System.out.println("Judul   : " + this.judul);
        System.out.println("Penulis : " + this.penulis);
    }   
}

class Komik2 extends Produk{
    int jumHalaman;
    
    public Komik2(String judul, String penulis, int jumHalaman){
        super(judul, penulis);
        this.jumHalaman = jumHalaman;
    }
    
    @Override
    void getInfoProduk(){
        System.out.println("Komik");
        System.out.println("Judul          : " + this.judul);
        System.out.println("Penulis        : " + this.penulis);
        System.out.println("Jumlah Halaman : " + this.jumHalaman + " Halaman");
    }
}

class Games2 extends Produk{
    int waktuMain;
    
    public Games2(String judul, String penulis, int waktuMain){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    
    @Override
    void getInfoProduk(){
        System.out.println("Games");
        System.out.println("Judul      : " + this.judul);
        System.out.println("Penulis    : " + this.penulis);
        System.out.println("Waktu Main : " + this.waktuMain + " Jam");
    }    
}
public class Nomor6_LanjutanNomor5 {
    public static void main(String[] args) {
        Komik2 k = new Komik2("Serial Experiments Lain", "Yoshitoshi Abe", 18);
        Games2 g = new Games2("Meinkref", "Markus Alexej Persson", 999);
        
        k.getInfoProduk();
        System.out.println("==================================");
        g.getInfoProduk();
    }
}
