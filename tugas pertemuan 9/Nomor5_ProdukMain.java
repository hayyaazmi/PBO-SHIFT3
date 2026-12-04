package pertemuan9;

class Produk{
    String judul, penulis;

    public Produk(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    
    void getInfoProduk(){
        System.out.println("Produk");
        System.out.println("Judul   : " + this.judul);
        System.out.println("Penulis : " + this.penulis);
    }   
}

class Komik extends Produk{ 
    public Komik(String judul, String penulis){
        super(judul, penulis);
    }
    
    @Override
    void getInfoProduk(){
        System.out.println("Komik");
        System.out.println("Judul   : " + this.judul);
        System.out.println("Penulis : " + this.penulis);
    }
}

class Games extends Produk{
    public Games(String judul, String penulis){
        super(judul, penulis);
        
    }
    
    @Override
    void getInfoProduk(){
        System.out.println("Games");
        System.out.println("Judul   : " + this.judul);
        System.out.println("Penulis : " + this.penulis);
        
    }    
}

public class Nomor5_ProdukMain {
    public static void main(String[] args) {
        Komik k = new Komik("Serial Experiments Lain", "Yoshitoshi Abe");
        Games g = new Games("Meinkref", "Markus Alexej Persson");
        
        k.getInfoProduk();
        System.out.println("==================================");
        g.getInfoProduk();
    }
}
