
import rumahsakit.model.Pasien;
import rumahsakit.data.DataPasien;
import rumahsakit.service.PasienService;
import rumahsakit.service.SortingService;
import rumahsakit.service.PengelolaanKamar;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Pasien> dataPasien = DataPasien.buatDataAwal();
        PasienService pasienService = new PasienService(dataPasien);
        PengelolaanKamar pengelolaanKamar = new PengelolaanKamar();

        int pilihan;

        do {
            System.out.println("\n===== SISTEM PENGELOLAAN DATA RUMAH SAKIT =====");
            System.out.println("1. Tambah Pasien");
            System.out.println("2. Tampilkan Pasien");
            System.out.println("3. Sorting Nama (Insertion Sort)");
            System.out.println("4. Sorting Umur (Merge Sort)");
            System.out.println("5. Pengelolaan Kamar (Greedy)");
            System.out.println("6. Keluar");
            System.out.print("Pilih menu: ");

            String pilihanMenu = input.nextLine().trim();

            switch (pilihanMenu) {
                case "1":
                    System.out.print("ID Pasien: ");
                    String id = input.nextLine();

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Umur: ");
                    int umur = Integer.parseInt(input.nextLine());

                    System.out.print("Jenis Kelamin (L/P): ");
                    String jk = input.nextLine();

                    System.out.print("Penyakit: ");
                    String penyakit = input.nextLine();

                    System.out.print("Ruang: ");
                    String ruang = input.nextLine();

                    System.out.print("Biaya: ");
                    double biaya = Double.parseDouble(input.nextLine());

                    Pasien pasien = new Pasien(
                            id, nama, umur, jk, penyakit, ruang, biaya
                    );

                    pasienService.tambahPasien(pasien);
                    break;

                case "2":
                    pasienService.tampilkanPasien();
                    break;

                case "3":
                    SortingService.insertionSort(dataPasien);
                    System.out.println("Data berhasil diurutkan berdasarkan nama.");
                    pasienService.tampilkanPasien();
                    break;

                case "4":
                    SortingService.mergeSort(dataPasien);
                    System.out.println("Data berhasil diurutkan berdasarkan umur.");
                    pasienService.tampilkanPasien();
                    break;

                case "5":
                    pengelolaanKamar.menu(input);
                    break;

                case "6":
                    System.out.println("Program selesai. Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (!pilihanMenuKeluar(pilihan = 0));
    }

    private static boolean pilihanMenuKeluar(int pilihan) {
        return pilihan == 6;
    }
}
