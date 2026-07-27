//========================================
// CLASS MAIN
//========================================
public class PlaylistRekursif {

    static Lagu[] playlist = {

        new Lagu("Perfect", "Ed Sheeran", 4.23),
        new Lagu("Shivers", "Ed Sheeran", 3.50),
        new Lagu("Fix You", "Coldplay", 4.52),
        new Lagu("Photograph", "Ed Sheeran", 4.80),
        new Lagu("Yellow", "Coldplay", 4.31)

    };

    /**
     * Tujuan:
     * Menghitung total durasi seluruh lagu menggunakan rekursi.
     *
     * Base Case:
     * Jika n == 0 maka tidak ada lagu yang dijumlahkan.
     *
     * Recursive Case:
     * Menjumlahkan durasi lagu terakhir dengan hasil
     * pemanggilan fungsi terhadap sisa lagu.
     *
     * Kompleksitas:
     * O(n)
     */
    public static double totalDurasi(Lagu[] list,int n){

        if(n==0){
            return 0;
        }

        return list[n-1].getDurasi()
                + totalDurasi(list,n-1);

    }

    /**
     * Tujuan:
     * Menampilkan playlist dari lagu terakhir hingga pertama.
     *
     * Base Case:
     * Jika index < 0 maka proses berhenti.
     *
     * Recursive Case:
     * Menampilkan lagu pada index saat ini,
     * kemudian memanggil fungsi pada index sebelumnya.
     *
     * Kompleksitas:
     * O(n)
     */
    public static void tampilkanMundur(Lagu[] list, int index){

        if(index < 0){
            return;
        }

        list[index].tampilkanInfo();

        tampilkanMundur(list, index - 1);

    }

    /**
     * Tujuan:
     * Mencari durasi lagu terpanjang menggunakan rekursi.
     *
     * Base Case:
     * Jika index == 0 maka durasi lagu pertama dikembalikan.
     *
     * Recursive Case:
     * Membandingkan durasi lagu saat ini dengan
     * durasi maksimum dari pemanggilan sebelumnya.
     *
     * Kompleksitas:
     * O(n)
     */
    public static Lagu cariDurasiTerpanjang(Lagu[] list, int index) {

        if (index == 0) {
            return list[0];
        }

        Lagu terbesar = cariDurasiTerpanjang(list, index - 1);

        if (list[index].getDurasi() > terbesar.getDurasi()) {
            return list[index];
        }

        return terbesar;

    }

    public static void main(String[] args) {

        //Hitung total durasi
        long start = System.nanoTime();

        double total =
                totalDurasi(playlist,playlist.length);

        long end = System.nanoTime();

        System.out.printf("Total Durasi Lagu = %.2f menit%n", total);

        System.out.println("Waktu Eksekusi : "
                + (end-start) + " ns");

        // Tampilkan playlist dari belakang
        start = System.nanoTime();

        System.out.println("\nDaftar Lagu (Terbalik):");

        tampilkanMundur(playlist, playlist.length - 1);

        end = System.nanoTime();

        System.out.println("Waktu Eksekusi : "
                + (end - start) + " ns");

        //Cari durasi paling panjang
        start = System.nanoTime();

        Lagu laguTerpanjang =
        cariDurasiTerpanjang(
                playlist,
                playlist.length - 1);

        end = System.nanoTime();

        System.out.printf(
            "%nLagu Terpanjang: %s (%.2f menit)%n",
            laguTerpanjang.getJudul(),
            laguTerpanjang.getDurasi()
    );

        System.out.println("Waktu Eksekusi : "
                + (end-start) + " ns"); 
    }
}