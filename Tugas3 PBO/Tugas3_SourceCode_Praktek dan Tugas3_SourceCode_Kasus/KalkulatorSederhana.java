// NIM: 13020240100
// Nama: Muh. Maulana Abrar
// Hari/Tanggal: 16 April 2026
// Waktu: 20:00 WITA
import java.util.Scanner;

// Class Kalkulator
class Kalkulator {
    // atribut private
    private double angka1;
    private double angka2;
    private char operator;

    // konstruktor
    public Kalkulator(double a1, double a2, char op) {
        this.angka1 = a1;
        this.angka2 = a2;
        this.operator = op;
    }

    // method tambah
    public double tambah() {
        return angka1 + angka2;
    }

    // method kurang
    public double kurang() {
        return angka1 - angka2;
    }

    // method kali
    public double kali() {
        return angka1 * angka2;
    }

    // method bagi (validasi)
    public double bagi() {
        if (angka2 == 0) {
            System.out.println("Error: pembagian dengan nol!");
            return 0;
        }
        return angka1 / angka2;
    }

    // method tampil hasil
    public void tampilHasil() {
        double hasil;

        switch (operator) {
            case '+':
                hasil = tambah();
                break;
            case '-':
                hasil = kurang();
                break;
            case '*':
                hasil = kali();
                break;
            case '/':
                hasil = bagi();
                break;
            default:
                System.out.println("Operator tidak dikenal!");
                return;
        }

        System.out.printf("Hasil: %.2f %c %.2f = %.2f\n",
                angka1, operator, angka2, hasil);
    }
}

// Class Main
public class KalkulatorSederhana{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lagi;

        do {
            System.out.print("Angka 1 : ");
            double a1 = sc.nextDouble();

            System.out.print("Angka 2 : ");
            double a2 = sc.nextDouble();

            System.out.print("Operator (+, -, *, /) : ");
            char op = sc.next().charAt(0);

            // membuat objek kalkulator
            Kalkulator k = new Kalkulator(a1, a2, op);

            // tampilkan hasil
            k.tampilHasil();

            System.out.print("\nHitung lagi? (y/n): ");
            lagi = sc.next().charAt(0);

            System.out.println();

        } while (lagi == 'y' || lagi == 'Y');

        System.out.println("Program selesai.");
    }
}