import java.util.Scanner;

public class Internet16{

    // Menerima array hasil uji dan jumlah uji gagal,
    // mengembalikan rata-rata kecepatan dari uji yang berhasil saja
    static double hitungRataRata(int[] hasil, int gagal) {
        int berhasil = hasil.length - gagal;
        if (berhasil == 0) {                    // semua uji gagal
            return 0;
        }
        int total = 0;
        for (int i = 0; i < hasil.length; i++) {
            total += hasil[i];                  // nilai 0 tidak mengubah total
        }
        return (double) total / berhasil;
    }

    // Menerima rata-rata, mengembalikan LAYAK atau TIDAK LAYAK
    static String tentukanStatus(double rata) {
        if (rata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] hasil = new int[5];
        int gagal = 0;

        // Langkah 1: input 5 hasil uji dan hitung uji yang gagal
        for (int i = 0; i < hasil.length; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = sc.nextInt();
            if (hasil[i] == 0) {
                gagal++;
            }
        }

        // Langkah 2 dan 3: panggil function dari main
        double rata = hitungRataRata(hasil, gagal);
        String status = tentukanStatus(rata);

        System.out.println();
        System.out.println("Jumlah uji gagal        : " + gagal);
        System.out.println("Rata-rata uji berhasil  : " + rata + " Mbps");
        System.out.println("Status                  : " + status);
    }
}