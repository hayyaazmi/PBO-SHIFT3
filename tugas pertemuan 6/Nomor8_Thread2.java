package pertemuan6;
import java.util.Scanner;

public class Nomor8_Thread2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        DataThreadDua dtd = new DataThreadDua();
        
        dtd.jumlahThread(s);
        dtd.runThread();
    }
}

class DataThreadDua{
    int n;
    
    void jumlahThread(Scanner s){
        while(true){
            try{
                System.out.print("Masukkan Jumlah Thread : ");
                n = s.nextInt();

                if(n <= 0){
                    System.out.println("Jumlah Thread Tidak Valid\n");
                    continue;
                }
                break;
            } catch(Exception e){
                System.err.println("Error: Masukkan Angka yang Valid\n");
                s.next();
            }
        }
    }
    void runThread(){
        System.out.println("Memulai Eksekusi " + n + " Thread Secara bersamaan\n");
        for(int i = 0; i < n; i++) {
            ThreadAnak ta = new ThreadAnak("Thread-" + (i + 1));
            ta.start();
        }
    }
}

class ThreadAnak extends Thread{
    String nama;
    
    public ThreadAnak(String nama){
        this.nama = nama;
    }
    
    @Override
    public void run(){
        for(int i = 0; i <= 3; i++) {
            System.out.println(nama + " Sedang Berjalan - Hitung Ke-" + (i + 1));
            try{
                Thread.sleep(500);
            } catch(Exception e){
                System.err.println(nama + " Mengalami Gangguan");
            }
        }
        System.out.println("\n" + nama + " Selesai");
    }
}
