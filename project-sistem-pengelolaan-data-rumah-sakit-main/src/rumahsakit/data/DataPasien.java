
package rumahsakit.data;

import rumahsakit.model.Pasien;
import java.util.ArrayList;

public class DataPasien {

    public static ArrayList<Pasien> buatDataAwal() {
        ArrayList<Pasien> data = new ArrayList<>();

        data.add(new Pasien("P001", "Andi", 25, "L", "Demam", "A1", 500000));
        data.add(new Pasien("P002", "Budi", 30, "L", "Flu", "A2", 350000));
        data.add(new Pasien("P003", "Citra", 22, "P", "Maag", "B1", 400000));
        data.add(new Pasien("P004", "Dewi", 35, "P", "Diabetes", "B2", 800000));
        data.add(new Pasien("P005", "Eko", 40, "L", "Hipertensi", "A1", 750000));
        data.add(new Pasien("P006", "Fitri", 28, "P", "Demam", "A2", 300000));
        data.add(new Pasien("P007", "Gilang", 45, "L", "Asma", "B1", 900000));
        data.add(new Pasien("P008", "Hana", 19, "P", "Flu", "B2", 250000));
        data.add(new Pasien("P009", "Indra", 50, "L", "Jantung", "A1", 1500000));
        data.add(new Pasien("P010", "Joko", 32, "L", "Maag", "A2", 450000));
        data.add(new Pasien("P011", "Karin", 27, "P", "Anemia", "B1", 550000));
        data.add(new Pasien("P012", "Lina", 38, "P", "Diabetes", "B2", 850000));
        data.add(new Pasien("P013", "Made", 29, "L", "Asma", "A1", 600000));
        data.add(new Pasien("P014", "Nina", 41, "P", "Hipertensi", "A2", 700000));
        data.add(new Pasien("P015", "Omar", 24, "L", "Demam", "B1", 300000));
        data.add(new Pasien("P016", "Putri", 33, "P", "Flu", "B2", 350000));
        data.add(new Pasien("P017", "Rian", 55, "L", "Jantung", "A1", 1600000));
        data.add(new Pasien("P018", "Sari", 26, "P", "Maag", "A2", 400000));
        data.add(new Pasien("P019", "Tono", 48, "L", "Diabetes", "B1", 950000));
        data.add(new Pasien("P020", "Wulan", 21, "P", "Anemia", "B2", 500000));

        return data;
    }
}
