package pertemuan10;

class Produk2{
    protected String judul;
    protected String penulis;

    public Produk2(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    
    public String getInfoProduk(){
        return "Judul: " + judul + ", Penulis: " + penulis;
    }   
}

class Komik2 extends Produk2{
    int jumHalaman;
    
    public Komik2(String judul, String penulis, int jumHalaman){
        super(judul, penulis);
        this.jumHalaman = jumHalaman;
    }
    
    @Override
    public String getInfoProduk(){
         return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumHalaman;
    }
}

class Games2 extends Produk2{
    int waktuMain;
    
    public Games2(String judul, String penulis, int waktuMain){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    
    @Override
    public String getInfoProduk(){
        return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }    
}

public class Nomor4_HakAkses {
    public static void main(String[] args) {
        Komik2 k = new Komik2("Serial Experiments Lain", "Yoshitoshi Abe", 18);
        Games2 g = new Games2("Meinkref", "Markus Alexej Persson", 999);
        
        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}