package pertemuan8;

class Rata{
    int jumData;
    double total, rata;

    Rata(int jumData, double total, double rata) {
        this.jumData = jumData;
        this.total = total;
        this.rata = rata;
    }
    
    void tampil(){        
        System.out.println("Total       : " + total);
        System.out.println("Jumlah Data : " + jumData);
        System.out.println("Rata-rata   : " + rata);
    }
}

class HitungRata{
    //objek sebagai nilai kembali
    Rata input(){
        double total = 189;
        int jumData = 8;
        double rata = total / jumData;
        return new Rata(jumData, total, rata);
    }
}

public class Nomor6_RataRata {
    public static void main(String[] args) {
        HitungRata hr = new HitungRata();
        Rata r = hr.input();
        r.tampil();
    }
}
