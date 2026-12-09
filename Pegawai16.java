import java.util.Scanner;

public class Pegawai16 {

    // Menerima array jam kerja satu pegawai, mengembalikan jam terbanyak dalam sehari
    static int cariJamTerbanyak(int[] jam) {
        int max = jam[0];
        for (int i = 1; i < jam.length; i++) {
            if (jam[i] > max) {
                max = jam[i];
            }
        }
        return max;
    }

    // Menerima total jam kerja, mengembalikan LEMBUR atau TIDAK LEMBUR
    static String tentukanStatusLembur(int total) {
        if (total > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int n = sc.nextInt();
        sc.nextLine();                          // buang sisa baris

        String[] nama = new String[n];
        int[][] jam = new int[n][5];            // baris = pegawai, kolom = hari

        // Input data seluruh pegawai
        for (int i = 0; i < n; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {                  // ulangi sampai jam valid (0-12)
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    int x = sc.nextInt();
                    if (x >= 0 && x <= 12) {
                        jam[i][j] = x;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();                      // buang sisa baris sebelum input nama berikutnya
        }

        // Proses tiap pegawai: jam terbanyak dan status lembur
        System.out.println("\n===== REKAP PER PEGAWAI =====");
        for (int i = 0; i < n; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jam[i][j];
            }
            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(total);

            System.out.println("Nama            : " + nama[i]);
            System.out.println("Total jam kerja : " + total);
            System.out.println("Jam terbanyak   : " + terbanyak);
            System.out.println("Status          : " + status);
            System.out.println();
        }

        // Total jam kerja seluruh pegawai pada tiap hari
        int[] totalHari = new int[5];
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < n; i++) {
                totalHari[j] += jam[i][j];
            }
        }

        System.out.println("===== TOTAL PER HARI =====");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalHari[j] + " jam");
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari "
                + (hariTertinggi + 1) + " (" + totalHari[hariTertinggi] + " jam)");
    }
}