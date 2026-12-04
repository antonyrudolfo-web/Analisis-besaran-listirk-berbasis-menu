import java.util.Scanner;

public class HukumOhm {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== ANALISIS HUKUM OHM ===");
            System.out.println("1. Hitung Tegangan (V = I x R)");
            System.out.println("2. Hitung Arus (I = V / R)");
            System.out.println("3. Hitung Hambatan (R = V / I)");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = in.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan arus (A): ");
                double i = in.nextDouble();
                System.out.print("Masukkan hambatan (Ohm): ");
                double r = in.nextDouble();
                if (i < 0 || r < 0) {
                    System.out.println("Error: nilai tidak boleh negatif!");
                } else {
                    System.out.println("Tegangan = " + (i * r) + " Volt");
                }

            } else if (pilihan == 2) {
                System.out.print("Masukkan tegangan (V): ");
                double v = in.nextDouble();
                System.out.print("Masukkan hambatan (Ohm): ");
                double r = in.nextDouble();
                if (v < 0 || r < 0) {
                    System.out.println("Error: nilai tidak boleh negatif!");
                } else if (r == 0) {
                    System.out.println("Error: hambatan tidak boleh nol!");
                } else {
                    double arus = v / r;
                    System.out.println("Arus = " + arus + " Ampere");
                    if (arus < 0.1) {
                        System.out.println("Kondisi arus: RENDAH");
                    } else if (arus <= 1) {
                        System.out.println("Kondisi arus: SEDANG");
                    } else {
                        System.out.println("Kondisi arus: TINGGI");
                    }
                }

            } else if (pilihan == 3) {
                System.out.print("Masukkan tegangan (V): ");
                double v = in.nextDouble();
                System.out.print("Masukkan arus (A): ");
                double i = in.nextDouble();
                if (v < 0 || i < 0) {
                    System.out.println("Error: nilai tidak boleh negatif!");
                } else if (i == 0) {
                    System.out.println("Error: arus tidak boleh nol!");
                } else {
                    System.out.println("Hambatan = " + (v / i) + " Ohm");
                }

            } else if (pilihan == 4) {
                System.out.println("Program selesai.");

            } else {
                System.out.println("Error: pilihan menu tidak valid!");
            }

        } while (pilihan != 4);
    }
}