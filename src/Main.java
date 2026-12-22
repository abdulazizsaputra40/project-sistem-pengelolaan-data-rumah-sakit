
import rumahsakit.model.Pasien;
import rumahsakit.data.DataPasien;
import rumahsakit.service.PasienService;
import rumahsakit.service.SortingService;
import rumahsakit.service.PengelolaanKamar;
import rumahsakit.algoritma.SearchService;
import rumahsakit.algoritma.BSTPasien;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Pasien> dataPasien = DataPasien.buatDataAwal();
        PasienService pasienService = new PasienService(dataPasien);
        PengelolaanKamar pengelolaanKamar = new PengelolaanKamar();

        while (true) {
            System.out.println("\n===== SISTEM PENGELOLAAN DATA RUMAH SAKIT =====");
            System.out.println("1. Tambah Pasien");
            System.out.println("2. Tampilkan Pasien");
            System.out.println("3. Sorting Nama (Insertion Sort)");
            System.out.println("4. Sorting Umur (Merge Sort)");
            System.out.println("5. Pengelolaan Kamar (Greedy)");
            System.out.println("6. Searching");
            System.out.println("7. Binary Search Tree (BST)");
            System.out.println("8. Huffman Coding ");
            System.out.println("9. Keluar");
            System.out.print("Pilih menu: ");

            String pilihan = input.nextLine().trim();

            switch (pilihan) {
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
                    System.out.println("Data diurutkan berdasarkan nama.");
                    pasienService.tampilkanPasien();
                    break;

                case "4":
                    SortingService.mergeSort(dataPasien);
                    System.out.println("Data diurutkan berdasarkan umur.");
                    pasienService.tampilkanPasien();
                    break;

                case "5":
                    pengelolaanKamar.menu(input);
                    break;

                case "6":
                    menuSearching(input, dataPasien);
                    break;

                case "7":
                    menuBST(input, dataPasien);
                    break;

                case "8":
                    System.out.println("Fitur Huffman Coding akan diintegrasikan oleh Tyas.");
                    break;

                case "9":
                    System.out.println("Program selesai. Terima kasih.");
                    return;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private static void menuSearching(
            Scanner input, ArrayList<Pasien> data) {

        System.out.println("\n=== MENU SEARCHING ===");
        System.out.println("1. Linear Search");
        System.out.println("2. Binary Search");
        System.out.print("Pilih: ");

        String pilihan = input.nextLine().trim();

        if (!pilihan.equals("1") && !pilihan.equals("2")) {
            System.out.println("Pilihan tidak tersedia.");
            return;
        }

        System.out.print("Masukkan ID pasien: ");
        String id = input.nextLine();

        Pasien hasil;

        if (pilihan.equals("1")) {
            hasil = SearchService.linearSearch(data, id);
        } else {
            hasil = SearchService.binarySearch(data, id);
        }

        tampilkanHasil(hasil);
    }

    private static void menuBST(
            Scanner input, ArrayList<Pasien> data) {

        BSTPasien bst = new BSTPasien();
        bst.bangunDariData(data);

        while (true) {
            System.out.println("\n=== MENU BINARY SEARCH TREE ===");
            System.out.println("1. Search Pasien");
            System.out.println("2. Inorder");
            System.out.println("3. Predecessor");
            System.out.println("4. Successor");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");

            String pilihan = input.nextLine().trim();

            switch (pilihan) {
                case "1":
                    System.out.print("ID pasien: ");
                    tampilkanHasil(bst.search(input.nextLine()));
                    break;

                case "2":
                    System.out.println("Data berdasarkan urutan ID:");
                    bst.inorder();
                    break;

                case "3":
                    System.out.print("ID acuan: ");
                    tampilkanHasil(bst.predecessor(input.nextLine()));
                    break;

                case "4":
                    System.out.print("ID acuan: ");
                    tampilkanHasil(bst.successor(input.nextLine()));
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    private static void tampilkanHasil(Pasien pasien) {
        if (pasien == null) {
            System.out.println("Pasien tidak ditemukan.");
        } else {
            System.out.println("Pasien ditemukan:");
            pasien.tampilkan();
        }
    }
}
