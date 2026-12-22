
package rumahsakit.algoritma;

import rumahsakit.model.Pasien;
import java.util.ArrayList;

public class BSTPasien {

    private static class Node {
        Pasien data;
        Node kiri, kanan;

        Node(Pasien data) {
            this.data = data;
        }
    }

    private Node root;

    // Memasukkan pasien ke BST
    public void insert(Pasien pasien) {
        root = insertRekursif(root, pasien);
    }

    private Node insertRekursif(Node node, Pasien pasien) {
        if (node == null) return new Node(pasien);

        int banding = pasien.getId()
                .compareToIgnoreCase(node.data.getId());

        if (banding < 0)
            node.kiri = insertRekursif(node.kiri, pasien);
        else if (banding > 0)
            node.kanan = insertRekursif(node.kanan, pasien);

        return node;
    }

    // Memasukkan seluruh data pasien
    public void bangunDariData(ArrayList<Pasien> data) {
        root = null;
        for (Pasien p : data) {
            insert(p);
        }
    }

    // Search
    public Pasien search(String id) {
        Node current = root;

        while (current != null) {
            int banding = id.compareToIgnoreCase(current.data.getId());

            if (banding == 0) return current.data;
            current = banding < 0 ? current.kiri : current.kanan;
        }

        return null;
    }

    // Inorder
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

    // Predecessor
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

    // Successor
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
