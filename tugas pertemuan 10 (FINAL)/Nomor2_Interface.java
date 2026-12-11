package pertemuan10;

public interface Nomor2_Interface {
    void tampil();
}

class Universitas implements Nomor2_Interface {
    String namaUni = "Universitas Suryakancana";
    String alamat = "Pasir Gede";
    String telepon = "08123-3210-3123";
    String provinsi = "Jawa Barat";
    String negara = "Indonesia";
    
    @Override
    public void tampil(){
        System.out.println("-------- Data Universitas Cianjur --------");
        System.out.println("Nama Universitas : " + namaUni);
        System.out.println("Alamat           : " + alamat);
        System.out.println("Telepon          : " + telepon);
        System.out.println("Provinsi         : " + provinsi);
        System.out.println("Negara           : " + negara);
    }
}

class Main {
    public static void main(String[] args) {
        Universitas u = new Universitas();
        u.tampil();
    }
}
