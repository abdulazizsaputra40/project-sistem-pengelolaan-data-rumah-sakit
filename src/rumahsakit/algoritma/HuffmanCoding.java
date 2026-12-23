package rumahsakit.algoritma;

import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeMap;

public class HuffmanCoding {

    // Simpul pohon Huffman
    private static class Node implements Comparable<Node> {
        char karakter;
        int frekuensi;
        int urutan;      // pemecah seri jika frekuensi sama
        Node kiri, kanan;

        Node(char karakter, int frekuensi, int urutan, Node kiri, Node kanan) {
            this.karakter = karakter;
            this.frekuensi = frekuensi;
            this.urutan = urutan;
            this.kiri = kiri;
            this.kanan = kanan;
        }

        boolean isDaun() {
            return kiri == null && kanan == null;
        }

        @Override
        public int compareTo(Node lain) {
            if (frekuensi != lain.frekuensi) {
                return Integer.compare(frekuensi, lain.frekuensi);
            }
            return Integer.compare(urutan, lain.urutan);
        }
    }

    // 1. Hitung frekuensi tiap karakter
    static Map<Character, Integer> hitungFrekuensi(String teks) {
        Map<Character, Integer> frekuensi = new TreeMap<>();
        for (char c : teks.toCharArray()) {
            frekuensi.put(c, frekuensi.getOrDefault(c, 0) + 1);
        }
        return frekuensi;
    }

    // 2. Bentuk pohon: gabungkan dua simpul terkecil sampai tersisa satu
    static Node bangunPohon(Map<Character, Integer> frekuensi) {
        PriorityQueue<Node> antrean = new PriorityQueue<>();
        int urutan = 0;
        for (Map.Entry<Character, Integer> e : frekuensi.entrySet()) {
            antrean.add(new Node(e.getKey(), e.getValue(), urutan++, null, null));
        }
        while (antrean.size() > 1) {
            Node kiri = antrean.poll();
            Node kanan = antrean.poll();
            antrean.add(new Node('\0', kiri.frekuensi + kanan.frekuensi, urutan++, kiri, kanan));
        }
        return antrean.poll();
    }

    // 3. Telusuri pohon: kiri = 0, kanan = 1
    static void buatKode(Node node, String kode, Map<Character, String> tabel) {
        if (node.isDaun()) {
            // teks dengan satu jenis karakter tetap butuh 1 bit
            tabel.put(node.karakter, kode.isEmpty() ? "0" : kode);
            return;
        }
        buatKode(node.kiri, kode + "0", tabel);
        buatKode(node.kanan, kode + "1", tabel);
    }

    static String encode(String teks, Map<Character, String> tabel) {
        StringBuilder hasil = new StringBuilder();
        for (char c : teks.toCharArray()) {
            hasil.append(tabel.get(c));
        }
        return hasil.toString();
    }

    static String decode(String bit, Node akar) {
        StringBuilder hasil = new StringBuilder();
        Node saatIni = akar;
        for (char b : bit.toCharArray()) {
            if (!akar.isDaun()) {
                saatIni = (b == '0') ? saatIni.kiri : saatIni.kanan;
            }
            if (saatIni.isDaun()) {
                hasil.append(saatIni.karakter);
                saatIni = akar;
            }
        }
        return hasil.toString();
    }

    private static void cetakPohon(Node node, String awalan, String label) {
        String isi = node.isDaun() ? "'" + node.karakter + "' " : "";
        System.out.println(awalan + label + isi + "(" + node.frekuensi + ")");
        if (!node.isDaun()) {
            cetakPohon(node.kiri, awalan + "    ", "0-- ");
            cetakPohon(node.kanan, awalan + "    ", "1-- ");
        }
    }

    public static void proses(String teks) {
        if (teks == null || teks.isEmpty()) {
            System.out.println("Data kosong, tidak bisa di-encode.");
            return;
        }
        Map<Character, Integer> frekuensi = hitungFrekuensi(teks);
        Node akar = bangunPohon(frekuensi);
        Map<Character, String> tabel = new TreeMap<>();
        buatKode(akar, "", tabel);

        System.out.println("\n--- Tabel Frekuensi dan Kode ---");
        for (char c : tabel.keySet()) {
            System.out.printf("'%c'  frekuensi: %-3d kode: %s%n", c, frekuensi.get(c), tabel.get(c));
        }

        System.out.println("\n--- Pohon Huffman ---");
        cetakPohon(akar, "", "");

        String hasil = encode(teks, tabel);
        int bitAwal = teks.length() * 8;
        System.out.println("\nTeks asli      : " + teks);
        System.out.println("Hasil encoding : " + hasil);
        System.out.println("Hasil decoding : " + decode(hasil, akar));
        System.out.println("Ukuran awal    : " + bitAwal + " bit (8 bit per karakter)");
        System.out.println("Ukuran Huffman : " + hasil.length() + " bit (belum termasuk tabel kode)");
        System.out.printf("Penghematan    : %.2f%%%n", 100.0 * (bitAwal - hasil.length()) / bitAwal);
    }
}