package pertemuan9;

class Kubus{
    private double sisi;
    public double volume;

    public Kubus(double sisi){
        this.sisi = sisi;
    }

    public void setSisi(double sisi){
        this.sisi = sisi;
    }
    
    public double getSisi(){
        return sisi;
    }
    
    void hitungVolume(){
        volume = getSisi() * getSisi() * getSisi();
    }
    
    void tampil(){
        hitungVolume();
        System.out.println("Sisi   : " + this.getSisi());
        System.out.println("Volume : " + this.volume);
    }
}
public class Nomor3_VolumeKubus {
    public static void main(String[] args) {
        Kubus k = new Kubus(5);
        k.tampil();
    }
}
