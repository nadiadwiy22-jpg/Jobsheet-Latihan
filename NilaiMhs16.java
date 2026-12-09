import java.util.Scanner;

public class NilaiMhs16 {

    // NA = 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas
    static double hitungNilaiAkhir(int kuis, int uts, int uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    // LULUS jika NA > 50
    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Fungsi bantu: baca nilai 0-100, ulangi jika tidak valid
    static int inputNilai(Scanner sc, String label) {
        while (true) {
            System.out.print(label + " (0-100): ");
            int x = sc.nextInt();
            if (x >= 0 && x <= 100) {
                return x;
            }
            System.out.println("Nilai tidak valid, ulangi!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlah = 0, lulus = 0, tidakLulus = 0;
        boolean lagi = true;

        while (lagi) {
            System.out.println("\nMahasiswa ke-" + (jumlah + 1));
            System.out.print("Nama: ");
            String nama = sc.nextLine();

            int kuis = inputNilai(sc, "Nilai Kuis");
            int uts = inputNilai(sc, "Nilai UTS");
            int uas = inputNilai(sc, "Nilai UAS");

            int totalTugas = 0;
            for (int k = 1; k <= 5; k++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + k);
            }
            sc.nextLine();                      // buang sisa baris
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("Nama        : " + nama);
            System.out.println("Rata Tugas  : " + rataTugas);
            System.out.printf("Nilai Akhir : %.2f%n", na);
            System.out.println("Status      : " + status);

            jumlah++;
            if (status.equals("LULUS")) {
                lulus++;
            } else {
                tidakLulus++;
            }

            // Tanya tambah mahasiswa, ulangi sampai jawaban y atau t
            String jawab;
            while (true) {
                System.out.print("Tambah mahasiswa? (y/t): ");
                jawab = sc.nextLine().trim().toLowerCase();
                if (jawab.equals("y") || jawab.equals("t")) {
                    break;
                }
                System.out.println("Masukkan y atau t!");
            }
            lagi = jawab.equals("y");
        }

        System.out.println("\n===== REKAP KELAS =====");
        System.out.println("Jumlah mahasiswa : " + jumlah);
        System.out.println("Jumlah lulus     : " + lulus);
        System.out.println("Jumlah tidak lulus: " + tidakLulus);
    }
}