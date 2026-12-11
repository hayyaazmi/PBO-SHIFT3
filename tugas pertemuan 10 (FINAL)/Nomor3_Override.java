package pertemuan10;

class Produk{
    String judul, penulis;

    public Produk(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    
    public String getInfoProduk(){
        return "Judul: " + judul + ", Penulis: " + penulis;
    }   
}

class Komik extends Produk{
    int jumHalaman;
    
    public Komik(String judul, String penulis, int jumHalaman){
        super(judul, penulis);
        this.jumHalaman = jumHalaman;
    }
    
    @Override
    public String getInfoProduk(){
         return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumHalaman;
    }
}

class Games extends Produk{
    int waktuMain;
    
    public Games(String judul, String penulis, int waktuMain){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    
    @Override
    public String getInfoProduk(){
        return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }    
}
public class Nomor3_Override {
    public static void main(String[] args) {
        Komik k = new Komik("Serial Experiments Lain", "Yoshitoshi Abe", 18);
        Games g = new Games("Meinkref", "Markus Alexej Persson", 999);
        
        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}