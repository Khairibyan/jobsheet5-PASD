public class Sum {
    int[] keuntungan;

    public Sum(int[] keuntungan) {
        this.keuntungan = keuntungan;
    }

    public int TotalBF() {
        int total = 0;
        for (int i = 0; i < keuntungan.length; i++) {
            total += keuntungan[i];
        }
        return total;
    }

    public int TotalDC(int left, int right) {
        if (left == right) {           
            return keuntungan[left];
        }
        int mid  = (left + right) / 2; 
        int lsum = TotalDC(left, mid); 
        int rsum = TotalDC(mid + 1, right); 
        return lsum + rsum;           
    }
}