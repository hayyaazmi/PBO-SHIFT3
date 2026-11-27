package pertemuan8;

class Baris{
    int[] data;
    
    Baris(int n){
        data = new int[n];
    }
    
    void tampil(){
        System.out.print("{");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if(i < data.length - 1){
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}

class IsiBaris{
    void isi(Baris b, int awal){
        b.data[0] = awal;
        for (int i = 1; i < b.data.length; i++) {
            b.data[i] = b.data[i - 1] * 2;
        }
    }
}
    
public class Nomor7_BarisanAngka {
    public static void main(String[] args) {
        Baris b1 = new Baris(5);
        System.out.print("Sebelum Diisi ");
        b1.tampil();
        
        IsiBaris ib = new IsiBaris();
        ib.isi(b1, 6);
        
        System.out.print("Sesudah Diisi ");
        b1.tampil();
    }
}
