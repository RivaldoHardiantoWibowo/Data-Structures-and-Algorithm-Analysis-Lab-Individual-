/*
 * Tugas Praktikum 1 - Personal (Week 5)
 * Class Comparison: demo operasi dan perbandingan waktu Array vs ArrayList.
 */
public class Comparison {

    public static void main(String[] args) {
        demo();
        perbandingan(1000);
    }

    // Demo operasi dengan data kecil
    static void demo() {
        int[] awal = {10, 20, 30, 40, 50};
        ArrayOperations arr = new ArrayOperations(10, awal);
        ArrayListOperations list = new ArrayListOperations(awal);

        System.out.println("Array Traversal: " + arr.traversal());
        System.out.println("ArrayList Traversal: " + list.traversal());

        System.out.println("Pencarian 30 dalam Array: Ditemukan di indeks " + arr.linearSearch(30));
        System.out.println("Pencarian 30 dalam ArrayList: Ditemukan di indeks " + list.cari(30));
        System.out.println("Binary search 40 dalam Array: Ditemukan di indeks " + arr.binarySearch(40));

        arr.sisipkan(2, 25);
        list.sisipkan(2, 25);
        System.out.println("Array setelah penyisipan elemen 25: " + arr.traversal());
        System.out.println("ArrayList setelah penyisipan elemen 25: " + list.traversal());

        arr.hapus(25);
        list.hapus(25);
        System.out.println("Array setelah penghapusan elemen 25: " + arr.traversal());
        System.out.println("ArrayList setelah penghapusan elemen 25: " + list.traversal());

        list.tambah(5);
        list.urutkan();
        System.out.println("ArrayList setelah tambah 5 dan diurutkan: " + list.traversal());
    }

    // Membandingkan waktu eksekusi dengan n elemen memakai System.nanoTime()
    static void perbandingan(int n) {
        int[] isi = new int[n];
        for (int i = 0; i < n; i++) isi[i] = i;

        ArrayOperations arr = new ArrayOperations(n + 1, isi);
        ArrayListOperations list = new ArrayListOperations(isi);

        long[] a = new long[4];
        long[] l = new long[4];
        long t;

        t = System.nanoTime(); arr.traversal();            a[0] = System.nanoTime() - t;
        t = System.nanoTime(); list.traversal();           l[0] = System.nanoTime() - t;

        t = System.nanoTime(); arr.linearSearch(n - 1);    a[1] = System.nanoTime() - t;
        t = System.nanoTime(); list.cari(n - 1);           l[1] = System.nanoTime() - t;

        t = System.nanoTime(); arr.sisipkan(n / 2, -1);    a[2] = System.nanoTime() - t;
        t = System.nanoTime(); list.sisipkan(n / 2, -1);   l[2] = System.nanoTime() - t;

        t = System.nanoTime(); arr.hapus(-1);              a[3] = System.nanoTime() - t;
        t = System.nanoTime(); list.hapus(-1);             l[3] = System.nanoTime() - t;

        String[] nama = {"Traversal", "Pencarian (linear)", "Penyisipan", "Penghapusan"};
        System.out.println("\nPerbandingan waktu eksekusi (" + n + " elemen)");
        System.out.println("+--------------------+------------+----------------+");
        System.out.printf("| %-18s | %-10s | %-14s |%n", "Operasi", "Array (ms)", "ArrayList (ms)");
        System.out.println("+--------------------+------------+----------------+");
        for (int i = 0; i < 4; i++) {
            System.out.printf(java.util.Locale.US, "| %-18s | %10.4f | %14.4f |%n",
                    nama[i], a[i] / 1e6, l[i] / 1e6);
        }
        System.out.println("+--------------------+------------+----------------+");
    }
}
