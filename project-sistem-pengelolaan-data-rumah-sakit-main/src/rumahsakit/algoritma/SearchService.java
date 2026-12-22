package rumahsakit.algoritma;

import rumahsakit.model.Pasien;
import java.util.ArrayList;
import java.util.Comparator;

public class SearchService {

    // Linear Search: memeriksa pasien satu per satu berdasarkan ID.
    public static Pasien linearSearch(ArrayList<Pasien> data, String id) {
        for (Pasien pasien : data) {
            if (pasien.getId().equalsIgnoreCase(id)) {
                return pasien;
            }
        }
        return null;
    }

    // Binary Search: memakai salinan data yang diurutkan berdasarkan ID.
    // Data utama tidak diubah.
    public static Pasien binarySearch(ArrayList<Pasien> data, String id) {
        ArrayList<Pasien> terurut = new ArrayList<>(data);
        terurut.sort(Comparator.comparing(Pasien::getId, String.CASE_INSENSITIVE_ORDER));

        int kiri = 0;
        int kanan = terurut.size() - 1;

        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            int hasil = terurut.get(tengah).getId().compareToIgnoreCase(id);

            if (hasil == 0) {
                return terurut.get(tengah);
            } else if (hasil < 0) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return null;
    }
}
