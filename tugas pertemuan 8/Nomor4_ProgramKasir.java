package pertemuan8;

class Kasir{
    double harga;
    int jumBarang;
    double diskon, total;
    
    //overload constructor
    Kasir(double harga) {
        this.harga = harga;
        this.jumBarang = 0;
        this.diskon = 0;
        hitungTotal();
    }
    Kasir(double harga, int jumBarang) {
        this.harga = harga;
        this.jumBarang = jumBarang;
        this.diskon = 0;
        hitungTotal();
    }
    Kasir(double harga, int jumBarang, double diskon) {
        this.harga = harga;
        this.jumBarang = jumBarang;
        this.diskon = diskon;
        hitungTotal();
    }
    
    void hitungTotal(){
        double subtotal = harga * jumBarang;
        total = subtotal - (subtotal * diskon / 100);
    }
    
    void tampil(){
        System.out.println("Harga Barang  : Rp" + harga);
        System.out.println("Jumlah Barang : " + jumBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total Harga   : Rp" + total);
        System.out.println();
    }
}

public class Nomor4_ProgramKasir {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(15000);
        Kasir k2 = new Kasir(15000, 5);
        Kasir k3 = new Kasir(15000, 5, 10);
        
        System.out.println("Tampil Harga Barang");
        k1.tampil();
        
        System.out.println("Tampil Harga Barang dan Jumlah Barang");
        k2.tampil();
        
        System.out.println("Tampil Lengkap");
        k3.tampil();
    }
}
