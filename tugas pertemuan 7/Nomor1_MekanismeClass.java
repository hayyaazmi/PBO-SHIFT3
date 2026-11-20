package pertemuan7;

//mekanisme sebuah kelas menjadi sebuah objek
//1. Mendefinisikan atau membuat kelas dengan nama tertentu
//2. Mendefinisikan atribut/tipe data yang merupakan apa yang dimiliki oleh kelas tersebut
//3. Membuat method untuk mendeklarasikan perilaku, yaitu apa yang bisa dilakukan oleh kelas tersebut
//4. Membuat objek baru (instansiasi) dengan kata kunci new pada kelas utama (nama_kelas alias = new nama_kelas)
//5. Mengisi data objek lalu menampilkan objek yang telah diisi datanya

class Hewan{ //1. membuat kelas dengan nama Hewan
    String nama, golongan_makan; //2. mendefinisikan atribut suatu kelas
    
    void tampil(){ //3. membuat method
        System.out.println(nama + " Merupakan Golongan Jenis Hewan " + golongan_makan);
    }
}
public class Nomor1_MekanismeClass {
    public static void main(String[] args) {
        Hewan h1 = new Hewan(); //4. membuat instansiasi (penamaan objek baru) dari kelas Hewan dengan
        Hewan h2 = new Hewan();
        
        //5. mengisi dan menampilkan data objek
        h1.nama = "Kucing";
        h1.golongan_makan = "Karnivora";
        h1.tampil();
    }
}
