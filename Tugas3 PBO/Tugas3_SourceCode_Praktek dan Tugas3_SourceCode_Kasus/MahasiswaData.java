import java.util.Scanner;

// Class Mahasiswa
class Mahasiswa {
    private String nama;
    private String nim;
    private int jumlahMK;
    private int[] nilai;

    // Konstruktor
    public Mahasiswa(String nama, String nim, int jumlahMK) {
        this.nama = nama;
        this.nim = nim;
        this.jumlahMK = jumlahMK;
        this.nilai = new int[jumlahMK]; // array di konstruktor
    }

    // Input nilai
    public void inputNilai(Scanner sc) {
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Nilai MK-" + (i + 1) + " : ");
            nilai[i] = sc.nextInt();
        }
    }

    // Hitung rata-rata
    public double hitungRataRata() {
        int total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += nilai[i];
        }
        return (double) total / jumlahMK;
    }

    // Tentukan grade
    public char tentukanGrade() {
        double avg = hitungRataRata();

        if (avg >= 85) {
            return 'A';
        } else if (avg >= 75) {
            return 'B';
        } else if (avg >= 60) {
            return 'C';
        } else {
            return 'D';
        }
    }

    // Status lulus
    public boolean lulus() {
        return hitungRataRata() >= 60;
    }

    // Tampilkan rapor
    public void tampilRapor() {
        System.out.println("\n=== RAPOR ===");
        System.out.println("Nama : " + nama);
        System.out.println("NIM  : " + nim);

        System.out.println("Nilai:");
        for (int i = 0; i < jumlahMK; i++) {
            System.out.println("MK-" + (i + 1) + " : " + nilai[i]);
        }

        double rata = hitungRataRata();
        System.out.printf("Rata-rata : %.2f\n", rata);
        System.out.println("Grade     : " + tentukanGrade());
        System.out.println("Lulus     : " + lulus());
    }
}

// Class Main
public class MahasiswaData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama : ");
        String nama = sc.nextLine();

        System.out.print("NIM : ");
        String nim = sc.nextLine();

        System.out.print("Jumlah MK : ");
        int jumlahMK = sc.nextInt();

        // Buat objek
        Mahasiswa mhs = new Mahasiswa(nama, nim, jumlahMK);

        // Input nilai
        mhs.inputNilai(sc);

        // Tampilkan hasil
        mhs.tampilRapor();
    }
}