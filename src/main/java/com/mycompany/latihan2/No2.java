import java.util.Scanner;


public class No2 {
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        
        System.out.print("Masukkan jumlah uang: ");
        int uang = input.nextInt();
        
        System.out.println("Apakah hujan? (true/false): ");
        boolean hujan = input.nextBoolean();
        
        if ((uang > 5000)&& (!hujan)) {
            System.out.println("Anda jadi membeli gorengan.");
        }else {
            System.out.println("Anda tidak membeli gorengan.");
        }
    }
}
