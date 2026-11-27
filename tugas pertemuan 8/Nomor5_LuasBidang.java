package pertemuan8;

class PersegiPanjang{
    double panjang, lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    double hitungLuas(){
        return panjang * lebar;
    }
    
    void tampil(PersegiPanjang putih){
        double luasLuar = this.hitungLuas();
        double luasSiputih = putih.hitungLuas();
        double luasSihitam = luasLuar - luasSiputih;
        
        System.out.println("Luas Bidang Luar  : " + luasLuar);
        System.out.println("Luas Bidang Putih : " + luasSiputih);
        System.out.println("Luas Bidang Hitam : " + luasSihitam);
    }
}

public class Nomor5_LuasBidang {
    public static void main(String[] args) {
        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang putih = new PersegiPanjang(8, 4);
        
        luar.tampil(putih);
    }   
}
