package pertemuan7;

class PersegiPanjang{
    double panjang, lebar;
    
    void isiKeliling(double panjang, double lebar){
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
    double KelilingPP(){
        double kelPP = 2 * (panjang + lebar);
        return kelPP;
    }
}
public class Nomor2_KelilingPersegiPanjang {
    public static void main(String[] args) {
        PersegiPanjang pp1 = new PersegiPanjang();
        
        pp1.isiKeliling(9, 4);
        System.out.println("Keliling Persegi Panjang : " + pp1.KelilingPP());
    }
}
