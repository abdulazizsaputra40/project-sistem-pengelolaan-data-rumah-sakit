package rumahsakit.service;

import rumahsakit.algoritma.SearchService;
import rumahsakit.model.Kamar;
import rumahsakit.model.Pasien;
import rumahsakit.model.PasienRawat;
import java.util.*;

public class PengelolaanKamar {
    private final List<Kamar> daftarKamar = new ArrayList<>();
    private final Map<String, PasienRawat> pasien = new LinkedHashMap<>();
    private final PriorityQueue<PasienRawat> antrean = new PriorityQueue<>(
            Comparator.<PasienRawat>comparingInt(p -> p.prioritas).thenComparingInt(p -> p.urutan));
    private int nomorUrut = 0;

    // Urutan kelas yang boleh dipakai untuk tiap prioritas (indeks = prioritas - 1)
    private static final String[][] PILIHAN = {
            {"ICU", "Kelas 1", "Kelas 2", "Kelas 3"},
            {"Kelas 1", "Kelas 2"},
            {"Kelas 2", "Kelas 3"},
            {"Kelas 3", "Kelas 2"}
    };

    public PengelolaanKamar() {
        daftarKamar.add(new Kamar("ICU-01", "ICU", 2));
        daftarKamar.add(new Kamar("A-101", "Kelas 1", 1));
        daftarKamar.add(new Kamar("B-201", "Kelas 2", 2));
        daftarKamar.add(new Kamar("C-301", "Kelas 3", 4));
    }

    // GREEDY: ambil kelas terbaik yang masih ada, lalu kamar dengan sisa bed paling sedikit
    private Kamar pilihKamar(int prioritas) {
        for (String kelas : PILIHAN[prioritas - 1]) {
            Kamar terbaik = null;
            for (Kamar k : daftarKamar) {
                if (k.getKelas().equals(kelas) && k.tersedia()
                        && (terbaik == null || k.getSisa() < terbaik.getSisa())) {
                    terbaik = k;
                }
            }
            if (terbaik != null) return terbaik;
        }
        return null;
    }

    public boolean daftarkan(String id, String nama, int prioritas) {
        if (pasien.containsKey(id) || prioritas < 1 || prioritas > 4) return false;
        PasienRawat p = new PasienRawat(id, nama, prioritas, nomorUrut++);
        pasien.put(id, p);
        antrean.add(p);
        return true;
    }

    public void tempatkanSemua() {
        if (antrean.isEmpty()) {
            System.out.println("Antrean kosong.");
            return;
        }
        List<PasienRawat> menunggu = new ArrayList<>();
        while (!antrean.isEmpty()) {
            PasienRawat p = antrean.poll(); // prioritas tertinggi dulu
            p.kamar = pilihKamar(p.prioritas);
            if (p.kamar == null) {
                menunggu.add(p);
                System.out.println(p.nama + " -> belum ada kamar, tetap antre");
            } else {
                p.kamar.isi();
                System.out.println(p.nama + " -> " + p.kamar.getNomor() + " (" + p.kamar.getKelas() + ")");
            }
        }
        antrean.addAll(menunggu);
    }

    public boolean pulangkan(String id) {
        PasienRawat p = pasien.remove(id);
        if (p == null) return false;
        if (p.kamar != null) p.kamar.kosongkan();
        else antrean.remove(p);
        return true;
    }

    public void tampilkanKamar() {
        System.out.printf("%n%-8s %-8s %-10s %-5s %s%n", "Nomor", "Kelas", "Kapasitas", "Sisa", "Status");
        for (Kamar k : daftarKamar) {
            System.out.printf("%-8s %-8s %-10d %-5d %s%n", k.getNomor(), k.getKelas(),
                    k.getKapasitas(), k.getSisa(), k.tersedia() ? "Tersedia" : "Penuh");
        }
    }

    public void tampilkanPasien() {
        if (pasien.isEmpty()) System.out.println("Belum ada pasien.");
        for (PasienRawat p : pasien.values()) {
            System.out.println(p.id + " | " + p.nama + " | prioritas " + p.prioritas + " | "
                    + (p.kamar == null ? "Antre" : p.kamar.getNomor()));
        }
    }

    public void menu(Scanner in, ArrayList<Pasien> data) {
        while (true) {
            System.out.println("\n=== PENGELOLAAN KAMAR (GREEDY) ===");
            System.out.println("1. Data & ketersediaan kamar\n2. Daftarkan pasien ke antrean");
            System.out.println("3. Tempatkan pasien (Greedy)\n4. Data penempatan pasien");
            System.out.println("5. Pasien pulang\n0. Kembali");
            System.out.print("Pilih: ");
            switch (in.nextLine().trim()) {
                case "1" -> tampilkanKamar();
                case "2" -> {
                    System.out.print("ID pasien: ");
                    Pasien ditemukan = SearchService.linearSearch(data, in.nextLine().trim());
                    if (ditemukan == null) {
                        System.out.println("ID tidak ada di data pasien.");
                        break;
                    }
                    System.out.println("Nama: " + ditemukan.getNama());
                    System.out.print("Prioritas (1=Darurat, 2=Berat, 3=Sedang, 4=Ringan): ");
                    String pr = in.nextLine().trim();
                    boolean ok = pr.matches("[1-4]")
                            && daftarkan(ditemukan.getId(), ditemukan.getNama(), Integer.parseInt(pr));
                    System.out.println(ok ? "Masuk antrean." : "Gagal: prioritas tidak valid atau sudah terdaftar.");
                }
                case "3" -> tempatkanSemua();
                case "4" -> tampilkanPasien();
                case "5" -> {
                    System.out.print("ID pasien: ");
                    System.out.println(pulangkan(in.nextLine().trim()) ? "Berhasil." : "ID tidak ditemukan.");
                }
                case "0" -> { return; }
                default -> System.out.println("Pilihan tidak valid.");
            }
        }
    }
}