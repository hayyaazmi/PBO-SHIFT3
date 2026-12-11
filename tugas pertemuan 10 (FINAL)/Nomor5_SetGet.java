package pertemuan10;

class Produk3{
    protected String judul;
    protected String penulis;

    public Produk3(String judul, String penulis){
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
    
    public String getInfoProduk(){
        return "Judul: " + judul + ", Penulis: " + penulis;
    }   
}

class Komik3 extends Produk3{
    int jumHalaman;
    
    public Komik3(String judul, String penulis, int jumHalaman){
        super(judul, penulis);
        this.jumHalaman = jumHalaman;
    }
    
    @Override
    public String getInfoProduk(){
         return "Komik | Judul: " + judul + ", Penulis: " + penulis + ", Jumlah Halaman: " + jumHalaman;
    }
}

class Games3 extends Produk3{
    int waktuMain;
    
    public Games3(String judul, String penulis, int waktuMain){
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }
    
    @Override
    public String getInfoProduk(){
        return "Games | Judul: " + judul + ", Penulis: " + penulis + ", Waktu Main: " + waktuMain + " jam";
    }    
}

public class Nomor5_SetGet {
    public static void main(String[] args) {
        Komik3 k = new Komik3("Serial Experiments Lain", "Yoshitoshi Abe", 18);
        Games3 g = new Games3("Meinkref", "Markus Alexej Persson", 999);
        
        k.setJudul("Despera");
        System.out.println("Judul Baru : " + k.getJudul());
        
        System.out.println(k.getInfoProduk());
        System.out.println(g.getInfoProduk());
    }
}