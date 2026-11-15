package pertemuan6;

public class Nomor10_DataCampur {
    public static void main(String[] args) {
        DataArrCampur dac = new DataArrCampur();
        
        dac.tampil();
    }
}

class DataArrCampur{
    Object[] data = {19, 0.2, "Java", true};
    
    void tampil(){
        System.out.print("Data : ");
        for(int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}
