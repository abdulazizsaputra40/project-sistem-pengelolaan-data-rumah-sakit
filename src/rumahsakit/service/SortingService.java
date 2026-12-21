
package rumahsakit.service;

import rumahsakit.model.Pasien;
import java.util.ArrayList;

public class SortingService {

    // Insertion Sort berdasarkan nama
    public static void insertionSort(ArrayList<Pasien> data) {
        for (int i = 1; i < data.size(); i++) {
            Pasien kunci = data.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    data.get(j).getNama().compareToIgnoreCase(kunci.getNama()) > 0) {
                data.set(j + 1, data.get(j));
                j--;
            }

            data.set(j + 1, kunci);
        }
    }

    // Merge Sort berdasarkan umur
    public static void mergeSort(ArrayList<Pasien> data) {
        if (data.size() <= 1) return;

        int tengah = data.size() / 2;

        ArrayList<Pasien> kiri =
                new ArrayList<>(data.subList(0, tengah));
        ArrayList<Pasien> kanan =
                new ArrayList<>(data.subList(tengah, data.size()));

        mergeSort(kiri);
        mergeSort(kanan);

        gabungkan(data, kiri, kanan);
    }

    private static void gabungkan(ArrayList<Pasien> data,
                                  ArrayList<Pasien> kiri,
                                  ArrayList<Pasien> kanan) {
        int i = 0, j = 0, k = 0;

        while (i < kiri.size() && j < kanan.size()) {
            if (kiri.get(i).getUmur() <= kanan.get(j).getUmur()) {
                data.set(k++, kiri.get(i++));
            } else {
                data.set(k++, kanan.get(j++));
            }
        }

        while (i < kiri.size()) {
            data.set(k++, kiri.get(i++));
        }

        while (j < kanan.size()) {
            data.set(k++, kanan.get(j++));
        }
    }
}
