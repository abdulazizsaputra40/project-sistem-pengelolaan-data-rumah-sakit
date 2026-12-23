
import rumahsakit.model.Pasien;
import rumahsakit.data.DataPasien;
import rumahsakit.service.PasienService;
import rumahsakit.service.SortingService;
import rumahsakit.service.PengelolaanKamar;
import rumahsakit.algoritma.SearchService;
import rumahsakit.algoritma.BSTPasien;
import rumahsakit.algoritma.HuffmanCoding;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Pasien> dataPasien = DataPasien.buatDataAwal();
        PasienService pasienService = new PasienService(dataPasien);
        PengelolaanKamar pengelolaanKamar = new PengelolaanKamar();

        while (true) {
            System.out.println();
            System.out.println("========================================");
            System.out.println("    SISTEM PENGELOLAAN DATA RUMAH SAKIT");
            System.out.println("========================================");
            System.out.println("1. Tambah Data Pasien");
            System.out.println("2. Tampilkan Data Pasien");
            System.out.println("3. Sorting Data Pasien");
            System.out.println("4. Searching Data Pasien");
            System.out.println("5. Binary Search Tree (BST)");
            System.out.println("6. Pengelolaan Kamar (Greedy)");
            System.out.println("7. Huffman Coding");
            System.out.println("8. Keluar");
            System.out.println("========================================");
            System.out.print("Pilih Menu: ");

            String pilihan = input.nextLine().trim();

            switch (pilihan) {
                case "1":
                    System.out.print("ID Pasien: ");
                    String id = input.nextLine().trim();

                    if (id.isEmpty() || SearchService.linearSearch(dataPasien, id) != null) {
                        System.out.println("ID kosong atau sudah dipakai.");
                        break;
                    }

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    int umur = (int) bacaAngka(input, "Umur: ");

                    System.out.print("Jenis Kelamin (L/P): ");
                    String jk = input.nextLine();

                    System.out.print("Penyakit: ");
                    String penyakit = input.nextLine();

                    System.out.print("Ruang: ");
                    String ruang = input.nextLine();

                    double biaya = bacaBiaya(input);

                    Pasien pasien = new Pasien(
                            id, nama, umur, jk, penyakit, ruang, biaya
                    );

                    pasienService.tambahPasien(pasien);
                    break;

                case "2":
                    pasienService.tampilkanPasien();
                    break;

                case "3":
                    menuSorting(input, dataPasien, pasienService);
                    break;

                case "4":
                    menuSearching(input, dataPasien);
                    break;

                case "5":
                    menuBST(input, dataPasien);
                    break;

                case "6":
                    pengelolaanKamar.menu(input, dataPasien);
                    break;

                case "7":
                    menuHuffman(input, dataPasien);
                    break;

                case "8":
                    System.out.println("Program selesai. Terima kasih.");
                    return;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        }
    }

    // Input angka bulat untuk umur
    private static double bacaAngka(Scanner input, String label) {
        while (true) {
            System.out.print(label);
            String teks = input.nextLine().trim();

            if (teks.matches("\\d{1,9}")) {
                return Double.parseDouble(teks);
            }

            System.out.println("Masukkan angka bulat yang benar.");
        }
    }

    // Input biaya yang menerima angka desimal
    private static double bacaBiaya(Scanner input) {
        while (true) {
            System.out.print("Biaya: ");
            String teks = input.nextLine().trim();

            try {
                double biaya = Double.parseDouble(teks);

                if (Double.isFinite(biaya) && biaya >= 0) {
                    return biaya;
                }

                System.out.println("Biaya tidak boleh negatif.");
            } catch (NumberFormatException e) {
                System.out.println("Masukkan biaya berupa angka, contoh: 500000.50");
            }
        }
    }

    private static void menuSorting(
            Scanner input, ArrayList<Pasien> data, PasienService service) {

        System.out.println("\n=== MENU SORTING ===");
        System.out.println("1. Berdasarkan Nama (Insertion Sort)");
        System.out.println("2. Berdasarkan Umur (Merge Sort)");
        System.out.print("Pilih: ");

        switch (input.nextLine().trim()) {
            case "1" -> {
                SortingService.insertionSort(data);
                System.out.println("Data diurutkan berdasarkan nama.");
                service.tampilkanPasien();
            }
            case "2" -> {
                SortingService.mergeSort(data);
                System.out.println("Data diurutkan berdasarkan umur.");
                service.tampilkanPasien();
            }
            default -> System.out.println("Pilihan tidak tersedia.");
        }
    }

    private static void menuHuffman(
            Scanner input, ArrayList<Pasien> data) {

        System.out.println("\n=== MENU HUFFMAN CODING ===");
        System.out.println("1. Encode data satu pasien");
        System.out.println("2. Encode daftar penyakit seluruh pasien");
        System.out.println("3. Encode teks sendiri");
        System.out.print("Pilih: ");

        switch (input.nextLine().trim()) {
            case "1" -> {
                System.out.print("ID pasien: ");
                Pasien p = SearchService.linearSearch(data, input.nextLine().trim());

                if (p == null) {
                    System.out.println("Pasien tidak ditemukan.");
                } else {
                    HuffmanCoding.proses(p.getNama() + " - " + p.getPenyakit());
                }
            }
            case "2" -> {
                StringBuilder teks = new StringBuilder();

                for (Pasien p : data) {
                    if (teks.length() > 0) {
                        teks.append(",");
                    }
                    teks.append(p.getPenyakit());
                }

                HuffmanCoding.proses(teks.toString());
            }
            case "3" -> {
                System.out.print("Masukkan teks: ");
                HuffmanCoding.proses(input.nextLine());
            }
            default -> System.out.println("Pilihan tidak tersedia.");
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
