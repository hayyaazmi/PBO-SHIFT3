package pertemuan6;

public class Nomor7_Thread {
    public static void main(String[] args) {
        DataThread t1 = new DataThread("Thread Satu");
        DataThread t2 = new DataThread("Thread Dua");
        
        t1.start();
        t2.start();
    }
}

class DataThread extends Thread{
    String nama;
    
    public DataThread(String nama){
        this.nama = nama;
    }
    
    @Override
    public void run(){
        for(int i = 0; i <= 5; i++) {
            System.out.println(nama + " Sedang Berjalan - Hitungan Ke-" + (i + 1));
            try{
                Thread.sleep(1000);
            } catch(Exception e){
                System.err.println(nama + " Mengalami Gangguan");
            }
        }
        System.out.println(nama + " Selesai Dieksekusi");
    }
}