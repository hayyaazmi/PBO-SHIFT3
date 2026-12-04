package pertemuan9;

class Hewan{
    String nama;

    public Hewan(String nama){
        this.nama = nama;
    }
    
    void makan(){
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends Hewan{
    public Kucing(String nama){
        super(nama);
    }
    
    String display(){
        return nama;
    }
}

public class Nomor4_HewanMain {
    public static void main(String[] args) {
        Kucing k = new Kucing("Teddy");
        System.out.println("Nama Hewan : " + k.display());
        k.makan();
    }
}
