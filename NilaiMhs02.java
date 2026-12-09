import java.util.Scanner;

public class NilaiMhs02 {

    // Menghitung Nilai Akhir (NA)
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    // Menentukan status kelulusan
    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Input nilai 0-100 dengan validasi ulang
    public static double inputNilai(Scanner sc, String label) {
        double nilai;
        do {
            System.out.print(label + ": ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        sc.nextLine(); // buang sisa enter
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.println("\n=== Mahasiswa ke-" + (jumlahMhs + 1) + " ===");
            System.out.print("Nama: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Nilai Kuis");
            double uts = inputNilai(sc, "Nilai UTS");
            double uas = inputNilai(sc, "Nilai UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(sc, "Nilai Tugas " + i);
            }
            double rataTugas = totalTugas / 5;

            // Panggil function dari main
            double nilaiAkhir = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(nilaiAkhir);

            System.out.println("\nNama        : " + nama);
            System.out.printf("Nilai Akhir : %.2f%n", nilaiAkhir);
            System.out.println("Status      : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("\nTambah mahasiswa? (y/t): ");
            lagi = sc.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n===== REKAP KELAS =====");
        System.out.println("Jumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}