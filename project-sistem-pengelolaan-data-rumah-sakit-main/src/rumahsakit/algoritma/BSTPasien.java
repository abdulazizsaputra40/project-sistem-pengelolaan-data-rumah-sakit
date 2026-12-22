package rumahsakit.algoritma;

import rumahsakit.model.Pasien;

public class BSTPasien {

    private static class Node {
        Pasien data;
        Node kiri;
        Node kanan;

        Node(Pasien data) {
            this.data = data;
        }
    }

    private Node root;

    // INSERT
    public void insert(Pasien pasien) {
        root = insertRekursif(root, pasien);
    }

    private Node insertRekursif(Node node, Pasien pasien) {
        if (node == null) return new Node(pasien);

        int banding = pasien.getId().compareToIgnoreCase(node.data.getId());
        if (banding < 0) {
            node.kiri = insertRekursif(node.kiri, pasien);
        } else if (banding > 0) {
            node.kanan = insertRekursif(node.kanan, pasien);
        }
        return node;
    }

    // SEARCH
    public Pasien search(String id) {
        Node hasil = root;
        while (hasil != null) {
            int banding = id.compareToIgnoreCase(hasil.data.getId());
            if (banding == 0) return hasil.data;
            hasil = banding < 0 ? hasil.kiri : hasil.kanan;
        }
        return null;
    }

    // INORDER
    public void inorder() {
        inorderRekursif(root);
    }

    private void inorderRekursif(Node node) {
        if (node != null) {
            inorderRekursif(node.kiri);
            node.data.tampilkan();
            inorderRekursif(node.kanan);
        }
    }

    // PREDECESSOR: ID terbesar yang masih lebih kecil dari ID target.
    public Pasien predecessor(String id) {
        Node current = root;
        Node kandidat = null;
        while (current != null) {
            int banding = id.compareToIgnoreCase(current.data.getId());
            if (banding > 0) {
                kandidat = current;
                current = current.kanan;
            } else {
                current = current.kiri;
            }
        }
        return kandidat == null ? null : kandidat.data;
    }

    // SUCCESSOR: ID terkecil yang masih lebih besar dari ID target.
    public Pasien successor(String id) {
        Node current = root;
        Node kandidat = null;
        while (current != null) {
            int banding = id.compareToIgnoreCase(current.data.getId());
            if (banding < 0) {
                kandidat = current;
                current = current.kiri;
            } else {
                current = current.kanan;
            }
        }
        return kandidat == null ? null : kandidat.data;
    }
}
