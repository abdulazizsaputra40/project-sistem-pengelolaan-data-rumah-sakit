import rumahsakit.model.Pasien;
import rumahsakit.data.DataPasien;
import rumahsakit.service.PasienService;
import rumahsakit.service.SortingService;
import rumahsakit.algoritma.SearchService;
import rumahsakit.algoritma.BSTPasien;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Pasien> dataPasien = DataPasien.buatDataAwal();
        PasienService pasienService = new PasienService(dataPasien);
        int pilihan;

        do {
            System.out.println("\n===== SISTEM PENGELOLAAN DATA RUMAH SAKIT =====");
            System.out.println("1. Tambah Pasien");
            System.out.println("2. Tampilkan Pasien");
            System.out.println("3. Sorting Nama (Insertion Sort)");
            System.out.println("4. Sorting Umur (Merge Sort)");
            System.out.println("5. Linear Search Pasien");
            System.out.println("6. Binary Search Pasien");
            System.out.println("7. BST - Tampilkan Inorder");
            System.out.println("8. BST - Search Pasien");
            System.out.println("9. BST - Predecessor");
            System.out.println("10. BST - Successor");
            System.out.println("11. Keluar");
            System.out.print("Pilih menu: ");

            while (!input.hasNextInt()) {
                System.out.print("Masukkan nomor menu: ");
                input.nextLine();
            }
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("ID Pasien: ");
                    String id = input.nextLine();
                    System.out.print("Nama: ");
                    String nama = input.nextLine();
                    System.out.print("Umur: ");
                    int umur = input.nextInt();
                    input.nextLine();
                    System.out.print("Jenis Kelamin (L/P): ");
                    String jk = input.nextLine();
                    System.out.print("Penyakit: ");
                    String penyakit = input.nextLine();
                    System.out.print("Ruang: ");
                    String ruang = input.nextLine();
                    System.out.print("Biaya: ");
                    double biaya = input.nextDouble();
                    input.nextLine();
                    pasienService.tambahPasien(new Pasien(id, nama, umur, jk, penyakit, ruang, biaya));
                    break;

                case 2:
                    pasienService.tampilkanPasien();
                    break;
                case 3:
                    SortingService.insertionSort(dataPasien);
                    System.out.println("Data berhasil diurutkan berdasarkan nama.");
                    pasienService.tampilkanPasien();
                    break;
                case 4:
                    SortingService.mergeSort(dataPasien);
                    System.out.println("Data berhasil diurutkan berdasarkan umur.");
                    pasienService.tampilkanPasien();
                    break;
                case 5: {
                    System.out.print("Masukkan ID pasien yang dicari: ");
                    String cari = input.nextLine();
                    Pasien hasil = SearchService.linearSearch(dataPasien, cari);
                    tampilkanHasilPencarian(hasil);
                    break;
                }
                case 6: {
                    System.out.print("Masukkan ID pasien yang dicari: ");
                    String cari = input.nextLine();
                    Pasien hasil = SearchService.binarySearch(dataPasien, cari);
                    tampilkanHasilPencarian(hasil);
                    break;
                }
                case 7: {
                    BSTPasien bst = buatBST(dataPasien);
                    System.out.println("\n=== DATA PASIEN BST (INORDER) ===");
                    bst.inorder();
                    break;
                }
                case 8: {
                    BSTPasien bst = buatBST(dataPasien);
                    System.out.print("Masukkan ID pasien yang dicari: ");
                    String cari = input.nextLine();
                    tampilkanHasilPencarian(bst.search(cari));
                    break;
                }
                case 9: {
                    BSTPasien bst = buatBST(dataPasien);
                    System.out.print("Masukkan ID acuan: ");
                    String cari = input.nextLine();
                    Pasien hasil = bst.predecessor(cari);
                    if (hasil == null) System.out.println("Predecessor tidak ditemukan.");
                    else { System.out.println("Predecessor:"); hasil.tampilkan(); }
                    break;
                }
                case 10: {
                    BSTPasien bst = buatBST(dataPasien);
                    System.out.print("Masukkan ID acuan: ");
                    String cari = input.nextLine();
                    Pasien hasil = bst.successor(cari);
                    if (hasil == null) System.out.println("Successor tidak ditemukan.");
                    else { System.out.println("Successor:"); hasil.tampilkan(); }
                    break;
                }
                case 11:
                    System.out.println("Program selesai. Terima kasih.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia.");
            }
        } while (pilihan != 11);

        input.close();
    }

    private static BSTPasien buatBST(ArrayList<Pasien> data) {
        BSTPasien bst = new BSTPasien();
        for (Pasien pasien : data) bst.insert(pasien);
        return bst;
    }

    private static void tampilkanHasilPencarian(Pasien hasil) {
        if (hasil == null) System.out.println("Data pasien tidak ditemukan.");
        else {
            System.out.println("Data pasien ditemukan!");
            hasil.tampilkan();
        }
    }
}
