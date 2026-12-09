import java.util.Scanner;

public class Pegawai02 {

    // Mengembalikan jam kerja terbanyak dalam sehari untuk satu pegawai
    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    // Menentukan status lembur berdasarkan total jam kerja
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine(); // buang sisa enter

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5]; // baris = pegawai, kolom = hari

        // Input data seluruh pegawai
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\n=== Pegawai ke-" + (i + 1) + " ===");
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = sc.nextInt();

                // Validasi: ulangi untuk hari yang sama sampai valid (0-12)
                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = sc.nextInt();
                }
            }
            sc.nextLine(); // buang sisa enter sebelum input nama berikutnya
        }

        // Proses tiap pegawai
        int[] totalPerHari = new int[5];

        System.out.println("\n===== REKAP PER PEGAWAI =====");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalPegawai += jam[i][j];
                totalPerHari[j] += jam[i][j]; // akumulasi total per kolom (hari)
            }

            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(totalPegawai);

            System.out.println("Nama                  : " + nama[i]);
            System.out.println("Total jam kerja       : " + totalPegawai);
            System.out.println("Jam terbanyak sehari  : " + terbanyak);
            System.out.println("Status                : " + status);
            System.out.println("-----------------------------");
        }

        // Total per hari dan hari tertinggi
        System.out.println("\n===== TOTAL JAM KERJA PER HARI =====");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j] + " jam");
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("\nHari dengan total jam kerja tertinggi: Hari "
                + (hariTertinggi + 1) + " (" + totalPerHari[hariTertinggi] + " jam)");

        sc.close();
    }
}