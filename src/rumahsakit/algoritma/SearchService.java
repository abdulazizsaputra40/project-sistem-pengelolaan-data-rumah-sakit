
package rumahsakit.algoritma;

import rumahsakit.model.Pasien;
import java.util.ArrayList;

public class SearchService {

    // Linear Search
    public static Pasien linearSearch(ArrayList<Pasien> data, String id) {
        for (Pasien p : data) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // Binary Search
    public static Pasien binarySearch(ArrayList<Pasien> data, String id) {
        ArrayList<Pasien> terurut = new ArrayList<>(data);

        // Insertion Sort berdasarkan ID
        for (int i = 1; i < terurut.size(); i++) {
            Pasien kunci = terurut.get(i);
            int j = i - 1;

            while (j >= 0 && terurut.get(j).getId()
                    .compareToIgnoreCase(kunci.getId()) > 0) {
                terurut.set(j + 1, terurut.get(j));
                j--;
            }
            terurut.set(j + 1, kunci);
        }

        int kiri = 0;
        int kanan = terurut.size() - 1;

        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            int hasil = terurut.get(tengah).getId()
                    .compareToIgnoreCase(id);

            if (hasil == 0) return terurut.get(tengah);
            if (hasil < 0) kiri = tengah + 1;
            else kanan = tengah - 1;
        }

        return null;
    }
}
