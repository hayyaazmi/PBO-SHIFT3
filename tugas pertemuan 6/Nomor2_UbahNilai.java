package pertemuan6;

public class Nomor2_UbahNilai {
    public static void main(String[] args) {
        DataNilai dn = new DataNilai();
        
        System.out.println("Nilai Array Sebelum Diubah");
        dn.tampil();
        
        dn.ubahNilai();
        
        System.out.println("\nNilai Array Setelah Diubah");
        dn.tampil();
    }
}

class DataNilai{
    String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};
    
    void tampil(){
        for(int i = 0; i < mobil.length; i++) {
            System.out.println("Mobil[" + i + "] : " + mobil[i] + " ");
        }
    }
    
    void ubahNilai(){
        for(int i = 0; i < mobil.length; i++) {
            if(mobil[i].equalsIgnoreCase("Suzuki")){
                mobil[i] = "Lemborjini";
                System.out.println("\nIndeks yang Diubah : " + i);
                System.out.println("Nilai Baru         : " + mobil[i]);
            }
        }
    }
}
