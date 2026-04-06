import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double makan, transport, belanja, total;
        double persenMakan, persenTransport, persenBelanja;

        // --- Statement Perintah (Input) ---
        System.out.print("Masukkan pengeluaran makan: ");
        makan = input.nextDouble();
        
        System.out.print("Masukkan pengeluaran transport: ");
        transport = input.nextDouble();
        
        System.out.print("Masukkan pengeluaran belanja: ");
        belanja = input.nextDouble();

        // --- Proses Perhitungan ---
        // 1. Hitung total pengeluaran
        total = makan + transport + belanja;

        // 2. Hitung persentase masing-masing pengeluaran
        persenMakan = (makan / total) * 100;
        persenTransport = (transport / total) * 100;
        persenBelanja = (belanja / total) * 100;

        // --- Statement Informasi (Output) ---
        System.out.println("\n--- Rincian Persentase Pengeluaran ---");
        System.out.println("Total Pengeluaran: Rp " + total);
        System.out.println("Persentase Makan     : " + persenMakan + "%");
        System.out.println("Persentase Transport : " + persenTransport + "%");
        System.out.println("Persentase Belanja   : " + persenBelanja + "%");
        input.close();
    }
}
