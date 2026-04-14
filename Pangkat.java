public class Pangkat {
    int nilai;    
    int pangkat;  

    public Pangkat(int nilai, int pangkat) {
        this.nilai   = nilai;
        this.pangkat = pangkat;
    }

    public double PangkatBF(int nilai, int pangkat) {
        double hasil = 1;
        for (int i = 0; i < pangkat; i++) {
            hasil *= nilai;
        }
        return hasil;
    }

    public double PangkatDC(int nilai, int pangkat) {
        if (pangkat == 0) {                         
            return 1;
        } else if (pangkat % 2 == 0) {               
            double half = PangkatDC(nilai, pangkat / 2);
            return half * half;                      
        } else {                                     
            return nilai * PangkatDC(nilai, pangkat - 1);
        }
    }
}