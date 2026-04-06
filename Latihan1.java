import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {

            double realisasi, kehadiran, tugas, uts, uas;
            double b_kehadiran, b_tugas, b_uts, b_uas, total;

            // Input
            System.out.print("Realisasi   : ");
            realisasi = input.nextDouble();

            System.out.print("Kehadiran   : ");
            kehadiran = input.nextDouble();

            System.out.print("Tugas       : ");
            tugas = input.nextDouble();

            System.out.print("UTS         : ");
            uts = input.nextDouble();

            System.out.print("UAS         : ");
            uas = input.nextDouble();

            // Proses
            if (realisasi != 0) {
                b_kehadiran = (kehadiran / realisasi) * 10;
            } else {
                b_kehadiran = 0;
            }

            b_tugas = tugas * 0.2;
            b_uts = uts * 0.3;
            b_uas = uas * 0.4;

            total = b_kehadiran + b_tugas + b_uts + b_uas;

            // Output
            System.out.println("\n=== HASIL ===");
            System.out.println("Realisasi   : " + realisasi);
            System.out.println("Kehadiran   : " + kehadiran);
            System.out.println("Tugas       : " + tugas);
            System.out.println("UTS         : " + uts);
            System.out.println("UAS         : " + uas);
            System.out.printf("Total       : %.2f\n", total);
        }
    }
}