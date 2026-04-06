import java.util.Scanner;

public class latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // S1: Statement Perintah (Input Dinamis)
        System.out.print("Masukkan biaya Makan: ");
        double makan = input.nextDouble();
        
        System.out.print("Masukkan biaya Transport: ");
        double transport = input.nextDouble();
        
        System.out.print("Masukkan biaya Belanja: ");
        double belanja = input.nextDouble();
        
        double diskonPersen = 0.10; // Diskon tetap 10%

        // --- P1: Proses Perhitungan ---
        double totalSebelumDiskon = makan + transport + belanja;
        double besarDiskon = totalSebelumDiskon * diskonPersen;
        double totalSetelahDiskon = totalSebelumDiskon - besarDiskon;
        
        // --- S2: Statement Informasi ---
        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("1. Total Sebelum Diskon : Rp " + totalSebelumDiskon);
        System.out.println("2. Besar Diskon (10%)   : Rp " + besarDiskon);
        System.out.println("3. Total Setelah Diskon : Rp " + totalSetelahDiskon);
        input.close();
    }
}