**Pertanyaan 5.2.3

1. Bagian `if` adalah base case, yaitu kondisi berhenti rekursi. Ketika n bernilai 0 atau 1, fungsi langsung mengembalikan 1 tanpa melakukan pemanggilan rekursif lagi, sehingga mencegah perulangan tak terbatas. Bagian `else` adalah recursive case, di mana fungsi memanggil dirinya sendiri dengan nilai `n-1` untuk memecah masalah menjadi sub-masalah yang lebih kecil sampai mencapai base case.

2. Bisa. Perulangan `for` pada `faktorialBF()` dapat diganti dengan `while` maupun `do-while` dan tetap menghasilkan output yang sama karena logika perkaliannya identik.

   Menggunakan while:
   ```java
   int faktorialBF(int n) {
       int fakto = 1;
       int i = 1;
       while (i <= n) {
           fakto *= i;
           i++;
       }
       return fakto;
   }
   ```
   Menggunakan do-while:
   ```java
   int faktorialBF(int n) {
       int fakto = 1;
       int i = 1;
       do {
           fakto *= i;
           i++;
       } while (i <= n);
       return fakto;
   }
   ```

3. `fakto *= i` adalah operasi iteratif pada Brute Force. Variabel fakto diperbarui langsung setiap putaran loop, akumulasi terjadi satu per satu dari 1 sampai n. Sedangkan `int fakto = n * faktorialDC(n-1)` adalah operasi rekursif pada Divide and Conquer. Setiap pemanggilan membuat stack frame baru dan hasil perkalian baru dihitung setelah semua rekursi selesai (backtrack). Perbedaan utamanya adalah BF tidak membutuhkan call stack tambahan, sedangkan DC menumpuk pemanggilan di call stack setiap rekursi.

4. `faktorialBF()` bekerja secara iteratif dengan menghitung 1×2×3×...×n satu per satu menggunakan loop. Penggunaan memori bersifat konstan O(1) karena hanya memakai satu variabel penampung. Sementara `faktorialDC()` bekerja secara rekursif dengan memecah masalah n! menjadi n×(n-1)! terus-menerus hingga base case tercapai. Penggunaan memorinya O(n) karena setiap rekursi menyimpan stack frame baru. Keduanya menghasilkan nilai yang sama, namun berbeda dalam pendekatan dan efisiensi memori.

---

**Pertanyaan 5.3.3**

1. `pangkatBF()` menggunakan pendekatan iteratif dengan mengalikan nilai dengan dirinya sendiri sebanyak pangkat kali melalui loop, sehingga kompleksitas waktunya O(n). `pangkatDC()` menggunakan Divide and Conquer rekursif dimana jika pangkat genap, masalah dibagi dua dengan rumus nilai^pangkat = half², sehingga jumlah operasi berkurang secara signifikan dengan kompleksitas O(log n).

2. Tahap combine sudah ada. Baris `return half * half` merupakan tahap combine, dimana setelah sub-masalah `pangkatDC(nilai, pangkat/2)` diselesaikan (conquer), hasilnya digabungkan kembali dengan mengkuadratkan nilai tersebut. Ketiga tahap D&C sudah lengkap: divide (membagi pangkat menjadi setengah), conquer (rekursi), dan combine (mengalikan half × half).

3. Berparameter tetap relevan karena lebih fleksibel dan bisa dipanggil dengan nilai berbeda dari luar class. Namun bisa juga dibuat tanpa parameter karena class sudah memiliki atribut `nilai` dan `pangkat`:
   ```java
   public double pangkatBF() {
       double hasil = 1;
       for (int i = 0; i < this.pangkat; i++) {
           hasil *= this.nilai;
       }
       return hasil;
   }
   ```
   Dipanggil cukup dengan `arr[i].pangkatBF()` tanpa argumen.

4. `pangkatBF()` mengalikan nilai secara berulang sebanyak eksponen kali, sederhana namun tidak efisien untuk eksponen besar karena selalu membutuhkan n operasi. `pangkatDC()` memanfaatkan sifat matematika dimana pangkat genap cukup dihitung setengahnya lalu dikuadratkan. Contohnya 2⁸ pada BF butuh 8 perkalian, sedangkan DC hanya butuh 3 langkah (2⁴ → 2² → 2¹ lalu kuadratkan). Ini membuat DC jauh lebih efisien dengan kompleksitas O(log n).

---

**Pertanyaan 5.4.3**

1. Variabel `mid` dibutuhkan sebagai titik tengah array untuk membagi masalah menjadi dua bagian yang seimbang. Tanpa `mid` kita tidak tahu di mana harus membelah array, dan pembagian yang seimbang ini memastikan tinggi pohon rekursi hanya O(log n).

2. Statement `lsum = totalDC(arr, l, mid)` dan `rsum = totalDC(arr, mid+1, r)` merupakan tahap conquer. Fungsi dipanggil rekursif untuk menjumlahkan sisi kiri (indeks `l` sampai `mid`) dan sisi kanan (indeks `mid+1` sampai `r`) secara terpisah. Hasilnya disimpan agar bisa digabungkan di tahap berikutnya.

3. `return lsum + rsum` diperlukan karena merupakan tahap combine. Setelah kedua sub-masalah kiri dan kanan selesai diselesaikan secara rekursif, hasilnya harus digabungkan untuk mendapatkan total keseluruhan. Inilah yang membedakan D&C dari sekadar rekursi biasa.

4. Base case dari `totalDC()` adalah kondisi `l == r`, yaitu saat rentang hanya terdiri dari satu elemen. Fungsi langsung mengembalikan `arr[l]` tanpa rekursi lebih lanjut karena tidak ada lagi yang perlu dibagi.

5. `totalDC()` bekerja dalam tiga tahap. Pertama divide, array dibagi di titik tengah `mid` menjadi sisi kiri `[l..mid]` dan kanan `[mid+1..r]`. Kedua conquer, setiap sisi dijumlahkan secara rekursif sampai mencapai base case yaitu satu elemen. Ketiga combine, `lsum + rsum` menggabungkan hasil kedua sisi menjadi total akhir. Hasilnya identik dengan `totalBF()`, namun `totalDC()` memperlihatkan pola pikir divide and conquer yang menjadi fondasi algoritma-algoritma canggih seperti Merge Sort.