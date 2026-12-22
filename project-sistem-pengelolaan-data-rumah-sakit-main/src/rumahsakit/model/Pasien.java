
package rumahsakit.model;

public class Pasien {
    private String id;
    private String nama;
    private int umur;
    private String jenisKelamin;
    private String penyakit;
    private String ruang;
    private double biaya;

    public Pasien(String id, String nama, int umur,
                  String jenisKelamin, String penyakit,
                  String ruang, double biaya) {
        this.id = id;
        this.nama = nama;
        this.umur = umur;
        this.jenisKelamin = jenisKelamin;
        this.penyakit = penyakit;
        this.ruang = ruang;
        this.biaya = biaya;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public int getUmur() { return umur; }
    public String getJenisKelamin() { return jenisKelamin; }
    public String getPenyakit() { return penyakit; }
    public String getRuang() { return ruang; }
    public double getBiaya() { return biaya; }

    public void setRuang(String ruang) {
        this.ruang = ruang;
    }

    public void tampilkan() {
        System.out.println(id + " | " + nama + " | " + umur
                + " | " + jenisKelamin + " | " + penyakit
                + " | " + ruang + " | Rp" + biaya);
    }
}
