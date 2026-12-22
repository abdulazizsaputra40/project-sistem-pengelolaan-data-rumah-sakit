package rumahsakit.model;

public class PasienRawat {
    public final String id;
    public final String nama;
    public final int prioritas; // 1 = Darurat, 2 = Berat, 3 = Sedang, 4 = Ringan
    public final int urutan;    // urutan daftar, penentu jika prioritas sama
    public Kamar kamar;         // null = masih antre

    public PasienRawat(String id, String nama, int prioritas, int urutan) {
        this.id = id;
        this.nama = nama;
        this.prioritas = prioritas;
        this.urutan = urutan;
    }
}

