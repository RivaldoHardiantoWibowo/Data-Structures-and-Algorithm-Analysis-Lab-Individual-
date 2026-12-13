/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Class ArrayOperations: operasi dasar pada array int berukuran tetap.
 */
public class ArrayOperations {

    int[] data;     // array penyimpan data
    int ukuran = 0; // jumlah elemen yang terisi

    ArrayOperations(int kapasitas, int[] isi) {
        data = new int[kapasitas];
        System.arraycopy(isi, 0, data, 0, isi.length);
        ukuran = isi.length;
    }

    // Traversal: menampilkan isi array dari indeks 0 sampai ukuran - 1. O(n)
    String traversal() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < ukuran; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[i]);
        }
        return sb.append("]").toString();
    }

    // Linear search: memeriksa elemen satu per satu. Mengembalikan indeks atau -1. O(n)
    int linearSearch(int nilai) {
        for (int i = 0; i < ukuran; i++) {
            if (data[i] == nilai) return i;
        }
        return -1;
    }

    // Binary search: array harus sudah terurut. Tiap langkah membuang separuh data. O(log n)
    int binarySearch(int nilai) {
        int kiri = 0, kanan = ukuran - 1;
        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;
            if (data[tengah] == nilai) return tengah;
            if (data[tengah] < nilai) kiri = tengah + 1;
            else kanan = tengah - 1;
        }
        return -1;
    }

    // Penyisipan: geser elemen ke kanan dengan System.arraycopy, lalu isi indeks tujuan. O(n)
    void sisipkan(int indeks, int nilai) {
        System.arraycopy(data, indeks, data, indeks + 1, ukuran - indeks);
        data[indeks] = nilai;
        ukuran++;
    }

    // Penghapusan: cari nilai, lalu geser elemen sesudahnya ke kiri. O(n)
    void hapus(int nilai) {
        int indeks = linearSearch(nilai);
        if (indeks == -1) return;
        System.arraycopy(data, indeks + 1, data, indeks, ukuran - indeks - 1);
        ukuran--;
    }
}
