package pertemuan10;

abstract class Produk4{
    protected String judul;
    protected String penulis;

    public Produk4(String judul, String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }
    
    abstract String getInfoProduk();
}

class Komik4 extends Produk4{
    int jumHalaman;
    
    public Komik4(String judul, String penulis, int jumHalaman){
        super(judul, penulis);
        this.jumHalaman = jumHalaman;
    }
    
    @Override
    public String getInfoProduk(){
         return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumHalaman;
    }
}

class Games4 extends Produk4{
    int waktuMain;
    
    public Games4(String judul, String penulis, int waktuMain){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    
    @Override
    public String getInfoProduk(){
        return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }    
}

public class Nomor6_Abstract {
    public static void main(String[] args) {
        Komik4 k = new Komik4("Serial Experiments Lain", "Yoshitoshi Abe", 18);
        Games4 g = new Games4("Meinkref", "Markus Alexej Persson", 999);
        
        k.setJudul("Despera");
        g.setPenulis("Gueh");
        System.out.println("Judul Baru Komik   : " + k.getJudul());
        System.out.println("Penulis Baru Games : " + g.getPenulis());
        
        System.out.println();
        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}