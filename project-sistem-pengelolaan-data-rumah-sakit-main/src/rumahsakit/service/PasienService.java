
package rumahsakit.service;

import rumahsakit.model.Pasien;
import java.util.ArrayList;

public class PasienService {
    private ArrayList<Pasien> daftarPasien;

    public PasienService(ArrayList<Pasien> daftarPasien) {
        this.daftarPasien = daftarPasien;
    }

    public void tambahPasien(Pasien pasien) {
        daftarPasien.add(pasien);
        System.out.println("Pasien berhasil ditambahkan.");
    }

    public void tampilkanPasien() {
        System.out.println("\nID | Nama | Umur | JK | Penyakit | Ruang | Biaya");

        for (Pasien pasien : daftarPasien) {
            pasien.tampilkan();
        }
    }

    public ArrayList<Pasien> getDaftarPasien() {
        return daftarPasien;
    }
}
