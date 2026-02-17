import java.util.Scanner; 

    public class No1 {
        public static void main(String[] args){
          
            Scanner input = new Scanner(System.in);
            
            //Input 3 Bilangan
            System.out.print("Masukkan bilangan pertama: ");
            int a = input.nextInt();
            
            System.out.print("Masukkan bilangan kedua: ");
            int b = input.nextInt();
            
            System.out.print("Masukkan bilangan ketiga: ");
            int c = input.nextInt();
            
            //Operasi bilangan
            int tambah = a + b + c;
            int kurang = a - b - c;
            int kali = a * b * c;
            
            System.out.println("Hasil penjumlahan = " + tambah);
            System.out.println("Hasil pengurangan = " + kurang);
            System.out.println("Hasil perkalian = " + kali);
            
            // Pembagian 
            if (b != 0 && c != 0) {
                double bagi = (double) a / b / c;
                System.out.println("Hasil pembagian   = " + bagi);
            } else {
                System.out.println("Pembagian tidak bisa dilakukan (ada pembagi nol).");
            }
    }
}