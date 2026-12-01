package Tugas_PakLalann_p11;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== DATA PEMILIK MOBIL ===");

        System.out.print("Nama Pemilik   : ");
        String nama = input.nextLine();

        System.out.print("Alamat         : ");
        String alamat = input.nextLine();

        Pemilik pemilik = new Pemilik(nama, alamat);

        System.out.print("\nMasukkan jumlah mobil (maksimal 5): ");
        int jumlah = input.nextInt();
        input.nextLine();

        while (jumlah < 0 || jumlah > 5) {
            System.out.print("Jumlah mobil harus 0 sampai 5. Masukkan kembali: ");
            jumlah = input.nextInt();
            input.nextLine();
        }
        for (int i = 0; i < jumlah; i++) {
            System.out.println("\n=== BELI MOBIL KE-" + (i + 1) + " ===");

            System.out.print("Merek           : ");
            String merek = input.nextLine();

            System.out.print("Nomor Plat      : ");
            String noPlat = input.nextLine();

            System.out.print("Tahun Keluaran  : ");
            long tahunKeluaran = input.nextLong();
            input.nextLine();

            Mobil mobil = new Mobil(merek, noPlat, tahunKeluaran);

            pemilik.beliMobil(mobil);
        }

        System.out.println("\n\n========== DATA PEMILIK MOBIL ==========");
        System.out.println("Pemilik Mobil : " + pemilik.getNama());
        System.out.println("Alamat        : " + pemilik.getAlamat());
        System.out.println("Jumlah Mobil  : " + pemilik.getJumlahMobil());

        System.out.println("\nData Mobil:");
        System.out.println("========================================");

        for (int i = 0; i < pemilik.getJumlahMobil(); i++) {
            Mobil mobil = pemilik.getMobil(i);

            System.out.println("Merek           : " + mobil.getMerek());
            System.out.println("No Plat         : " + mobil.getNoPlat());
            System.out.println("Tahun Keluaran  : " + mobil.getTahunKeluaran());
            System.out.println("========================================");
        }

        input.close();
    }
}
