package rumahsakit.model;
public class Kamar {
    private final String nomor;
    private final String kelas;
    private final int kapasitas;
    private int terisi;

    public Kamar(String nomor, String kelas, int kapasitas) {
        this.nomor = nomor;
        this.kelas = kelas;
        this.kapasitas = kapasitas;
    }

    public String getNomor() { return nomor; }
    public String getKelas() { return kelas; }
    public int getKapasitas() { return kapasitas; }
    public int getSisa() { return kapasitas - terisi; }
    public boolean tersedia() { return getSisa() > 0; }
    public void isi() { if (tersedia()) terisi++; }
    public void kosongkan() { if (terisi > 0) terisi--; }
}
