import java.util.ArrayList;
import java.util.Collections;

/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Class ArrayListOperations: operasi dasar pada ArrayList<Integer>.
 */
public class ArrayListOperations {

    ArrayList<Integer> data = new ArrayList<>();

    ArrayListOperations(int[] isi) {
        for (int nilai : isi) data.add(nilai);
    }

    // Traversal: menampilkan seluruh elemen. O(n)
    String traversal() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < data.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(data.get(i));
        }
        return sb.append("]").toString();
    }

    // Menambahkan elemen di akhir list. O(1) rata-rata
    void tambah(int nilai) {
        data.add(nilai);
    }

    // Menyisipkan elemen di indeks tertentu (elemen setelahnya digeser otomatis). O(n)
    void sisipkan(int indeks, int nilai) {
        data.add(indeks, nilai);
    }

    // Menghapus berdasarkan nilai. Integer.valueOf agar yang terpanggil remove(Object). O(n)
    void hapus(int nilai) {
        data.remove(Integer.valueOf(nilai));
    }

    // Mencari elemen dengan indexOf. Mengembalikan indeks atau -1. O(n)
    int cari(int nilai) {
        return data.indexOf(nilai);
    }

    // Mengurutkan ascending dengan Collections.sort. O(n log n)
    void urutkan() {
        Collections.sort(data);
    }
}
