// Nama: Muhammad Riyandi
// NPM: 2410010038

package tugas;

public class MainTugas {
    public static void main(String[] args) {
        // Array dengan ukuran tetap untuk menyimpan kategori
        String[] kategori = {
            "Makanan",
            "Minuman",
            "Peralatan"
        };

        System.out.println("== Daftar Kategori ==");

        for (int i = 0; i < kategori.length; i++) {
            System.out.println((i + 1) + ". " + kategori[i]);
        }

        System.out.println();

        // Membuat objek Gudang dan menambahkan lima barang
        Gudang gudang = new Gudang("barang.txt");

        gudang.tambahBarang(
                new Barang("Beras", 15000, 20)
        );

        gudang.tambahBarang(
                new Barang("Gula", 14000, 15)
        );

        gudang.tambahBarang(
                new Barang("Teh", 8000, 10)
        );

        gudang.tambahBarang(
                new Barang("Air Mineral", 5000, 25)
        );

        gudang.tambahBarang(
                new Barang("Sapu", 25000, 5)
        );

        gudang.tampilkanSemua();
        gudang.simpanKeBerkas();

        System.out.println();

        // Membuat objek Gudang baru dan memuat data dari berkas
        Gudang gudangLain = new Gudang("barang.txt");

        gudangLain.muatDariBerkas();
        gudangLain.tampilkanSemua();

        System.out.println(
                "Total nilai persediaan: Rp"
                + gudangLain.totalNilai()
        );
    }
}