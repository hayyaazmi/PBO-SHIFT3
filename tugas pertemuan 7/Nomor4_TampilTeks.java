package pertemuan7;

class SumpahPemuda{
    SumpahPemuda(){
        System.out.print("Kami putra dan putri Indonesia, ");
    }
    
    void tampilFull(){
        System.out.println("mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("Kami putra dan putri Indonesia, mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("Kami putra dan putri Indonesia, menjunjung bahasa persatuan, bahasa Indonesia.");
    }
}

public class Nomor4_TampilTeks {
    public static void main(String[] args) {
        System.out.println("IKRAR SUMPAH PEMUDA");
        SumpahPemuda sp = new SumpahPemuda();
        
        sp.tampilFull();
    }
}
