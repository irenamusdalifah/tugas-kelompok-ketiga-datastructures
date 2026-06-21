/**
 * Tugas Kelompok ke-1
 * Week 3
 * Introduction to OOP & Data Structures.
 * 
 * Identitas Kelompok:
 * Nama: SAPTO TRIYANTO          | NIM : 2602200400
 * Nama: BAGUS PAHLEFI           | NIM : 2602303286
 * Nama: IRENA MUSDALIFAH PERDANI | NIM : 2902795136
 * Nama: RAHAYU PENI HANDAYANI   | NIM : 2902795142
 * Nama: RAIHAN IBRAHIM SENTOSA  | NIM : 2902799815
 * 
 * Program: PlaylistOOP.java
 * Deskripsi: Sistem manajemen playlist musik sederhana dengan OOP.
 */

// Class Lagu - merepresentasikan setiap lagu dengan atribut private
class Lagu {
    private String judul;
    private String artis;
    private double durasi;
    
    // Constructor untuk inisialisasi objek Lagu
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }
    
    // Getter dan Setter untuk mengakses atribut private (Enkapsulasi)
    public String getJudul() {
        return judul;
    }
    
    public void setJudul(String judul) {
        this.judul = judul;
    }
    
    public String getArtis() {
        return artis;
    }
    
    public void setArtis(String artis) {
        this.artis = artis;
    }
    
    public double getDurasi() {
        return durasi;
    }
    
    public void setDurasi(double durasi) {
        this.durasi = durasi;
    }
    
    // Method untuk menampilkan informasi lengkap lagu
    public void tampilkanInfo() {
        System.out.println("Judul : " + judul);
        System.out.println("Artis : " + artis);
        System.out.println("Durasi: " + durasi + " menit");
        System.out.println("------------------------");
    }
}

// Class User - superclass untuk Admin dan Member
class User {
    protected String username;
    protected String peran;
    
    public User(String username, String peran) {
        this.username = username;
        this.peran = peran;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPeran() {
        return peran;
    }
    
    public void setPeran(String peran) {
        this.peran = peran;
    }
    
    // Method yang akan di-override oleh subclass (Polymorphism)
    public void tampilkanAkses() {
        System.out.println("User " + username + " memiliki akses dasar.");
    }
}

// Class Admin - mewarisi class User (Inheritance)
class Admin extends User {
    public Admin(String username) {
        super(username, "Admin");
    }
    
    /*
     * LOGIKA METHOD tambahLagu:
     * Method ini menerima array playlist, judul, artis, dan durasi lagu.
     * Kemudian melakukan iterasi dari indeks 0 hingga akhir array untuk mencari
     * posisi kosong (null). Jika ditemukan posisi kosong, maka objek Lagu baru
     * dibuat dan disimpan di posisi tersebut, lalu menampilkan pesan sukses.
     * Jika array penuh (tidak ada null), maka menampilkan pesan error.
     */
    public void tambahLagu(Lagu[] playlist, String judul, String artis, double durasi) {
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] == null) {
                playlist[i] = new Lagu(judul, artis, durasi);
                System.out.println("Lagu \"" + judul + "\" berhasil ditambahkan oleh Admin " + username + ".");
                return;
            }
        }
        System.out.println("Playlist penuh! Tidak dapat menambahkan lagu baru.");
    }
    
    /*
     * LOGIKA METHOD lihatDaftarLagu:
     * Method ini melakukan iterasi seluruh array playlist.
     * Untuk setiap elemen yang tidak null, menampilkan judul, artis, dan durasi.
     * Jika semua elemen null, maka menampilkan pesan bahwa playlist kosong.
     */
    public void lihatDaftarLagu(Lagu[] playlist) {
        System.out.println("\n=== Daftar Lagu (Admin " + username + ") ===");
        boolean kosong = true;
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null) {
                System.out.println((i + 1) + ". " + playlist[i].getJudul() + " - " + playlist[i].getArtis() + " (" + playlist[i].getDurasi() + " menit)");
                kosong = false;
            }
        }
        if (kosong) {
            System.out.println("Belum ada lagu dalam playlist.");
        }
        System.out.println("====================================\n");
    }
    
    // Override method tampilkanAkses (Polymorphism)
    @Override
    public void tampilkanAkses() {
        System.out.println("Admin " + username + " memiliki akses penuh: menambah lagu dan melihat daftar lagu.");
    }
}

// Class Member - mewarisi class User (Inheritance)
class Member extends User {
    public Member(String username) {
        super(username, "Member");
    }
    
    /*
     * LOGIKA METHOD telusuriLagu:
     * Method ini menerima array playlist dan kata kunci pencarian.
     * Melakukan iterasi seluruh array, untuk setiap elemen yang tidak null
     * memeriksa apakah judul atau artis mengandung kata kunci (case-insensitive).
     * Jika ditemukan, menampilkan info lengkap lagu tersebut.
     * Jika tidak ditemukan, menampilkan pesan tidak ada lagu yang cocok.
     */
    public void telusuriLagu(Lagu[] playlist, String kataKunci) {
        System.out.println("\n=== Hasil Pencarian untuk \"" + kataKunci + "\" ===");
        boolean ditemukan = false;
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null) {
                if (playlist[i].getJudul().toLowerCase().contains(kataKunci.toLowerCase()) ||
                    playlist[i].getArtis().toLowerCase().contains(kataKunci.toLowerCase())) {
                    System.out.println("Lagu ditemukan:");
                    playlist[i].tampilkanInfo();
                    ditemukan = true;
                }
            }
        }
        if (!ditemukan) {
            System.out.println("Tidak ada lagu yang cocok dengan kata kunci \"" + kataKunci + "\".");
        }
        System.out.println("==========================================\n");
    }
    
    /*
     * LOGIKA METHOD lihatDetailLagu:
     * Method ini menerima array playlist dan indeks yang dicari.
     * Mengecek apakah indeks valid (0 sampai panjang array-1) dan apakah
     * elemen pada indeks tersebut tidak null. Jika valid, tampilkan info lagu.
     * Jika tidak valid, tampilkan pesan error.
     */
    public void lihatDetailLagu(Lagu[] playlist, int indeks) {
        if (indeks >= 0 && indeks < playlist.length && playlist[indeks] != null) {
            System.out.println("\n=== Detail Lagu (Member " + username + ") ===");
            playlist[indeks].tampilkanInfo();
        } else {
            System.out.println("\nLagu tidak ditemukan pada indeks " + indeks + ".");
        }
    }
    
    /*
     * LOGIKA METHOD hitungRataRataDurasi:
     * Method ini menghitung total durasi semua lagu dan membaginya
     * dengan jumlah lagu yang ada. Melakukan iterasi seluruh array,
     * menjumlahkan durasi dari elemen yang tidak null, dan menghitung
     * jumlah lagu. Jika tidak ada lagu, mengembalikan 0.
     */
    public double hitungRataRataDurasi(Lagu[] playlist) {
        double totalDurasi = 0;
        int jumlahLagu = 0;
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null) {
                totalDurasi += playlist[i].getDurasi();
                jumlahLagu++;
            }
        }
        if (jumlahLagu == 0) {
            System.out.println("Playlist kosong, rata-rata durasi = 0.");
            return 0;
        }
        double rataRata = totalDurasi / jumlahLagu;
        System.out.println("\nRata-rata durasi lagu: " + String.format("%.2f", rataRata) + " menit");
        System.out.println("(Total durasi: " + totalDurasi + " menit dari " + jumlahLagu + " lagu)");
        return rataRata;
    }
    
    // Override method tampilkanAkses (Polymorphism)
    @Override
    public void tampilkanAkses() {
        System.out.println("Member " + username + " memiliki akses: menelusuri lagu, melihat detail, dan menghitung rata-rata durasi.");
    }
}

// Class utama - PlaylistOOP
public class PlaylistOOP {
    public static void main(String[] args) {
        System.out.println("================================================================");
        System.out.println("   SISTEM MANAJEMEN PLAYLIST MUSIK SEDERHANA - OOP");
        System.out.println("================================================================");
        System.out.println("Kelompok 1:");
        System.out.println("SAPTO TRIYANTO          |  NIM : 2602200400");
        System.out.println("BAGUS PAHLEFI           |  NIM : 2602303286");
        System.out.println("IRENA MUSDALIFAH PERDANI |  NIM : 2902795136");
        System.out.println("RAHAYU PENI HANDAYANI   |  NIM : 2902795142");
        System.out.println("RAIHAN IBRAHIM SENTOSA  |  NIM : 2902799815");
        System.out.println("================================================================");
        System.out.println();
        
        // Membuat array untuk menyimpan objek Lagu dengan kapasitas 10
        Lagu[] playlist = new Lagu[10];
        
        // Membuat objek Admin dan Member
        Admin admin = new Admin("Admin_Dewi");
        Member member = new Member("Member_Joko");
        
        // Demo polymorphism - menampilkan akses masing-masing user
        System.out.println(">>> DEMONSTRASI POLYMORPHISM:");
        admin.tampilkanAkses();
        member.tampilkanAkses();
        System.out.println();
        
        // ===== ADMIN MENAMBAHKAN LAGU =====
        System.out.println(">>> ADMIN MENAMBAHKAN LAGU KE PLAYLIST:");
        admin.tambahLagu(playlist, "Halo", "Budi", 4.5);
        admin.tambahLagu(playlist, "Cinta", "Ani", 3.2);
        admin.tambahLagu(playlist, "Bintang", "Cahaya", 5.0);
        admin.tambahLagu(playlist, "Senja", "Dewi", 3.8);
        admin.tambahLagu(playlist, "Rindu", "Eka", 4.0);
        System.out.println();
        
        // ===== ADMIN MELIHAT DAFTAR LAGU =====
        System.out.println(">>> ADMIN MELIHAT DAFTAR LAGU:");
        admin.lihatDaftarLagu(playlist);
        
        // ===== MEMBER MENELUSURI LAGU =====
        System.out.println(">>> MEMBER MENELUSURI LAGU DENGAN KATA KUNCI:");
        member.telusuriLagu(playlist, "ha");
        member.telusuriLagu(playlist, "dewi");
        
        // ===== MEMBER MELIHAT DETAIL LAGU =====
        System.out.println(">>> MEMBER MELIHAT DETAIL LAGU:");
        member.lihatDetailLagu(playlist, 2);
        member.lihatDetailLagu(playlist, 7); // Indeks tidak ada
        
        // ===== MEMBER MENGHITUNG RATA-RATA DURASI =====
        System.out.println(">>> MEMBER MENGHITUNG RATA-RATA DURASI:");
        member.hitungRataRataDurasi(playlist);
        
        // ===== MENAMPILKAN SEMUA INFO LAGU =====
        System.out.println("\n>>> SEMUA INFO LAGU DALAM PLAYLIST:");
        for (int i = 0; i < playlist.length; i++) {
            if (playlist[i] != null) {
                System.out.println("Lagu ke-" + (i + 1) + ":");
                playlist[i].tampilkanInfo();
            }
        }
        
        // ===== DEMONSTRASI ENKAPSULASI =====
        System.out.println(">>> DEMONSTRASI ENKAPSULASI (GETTER & SETTER):");
        System.out.println("Sebelum diubah - Judul: " + playlist[0].getJudul() + ", Durasi: " + playlist[0].getDurasi() + " menit");
        playlist[0].setDurasi(5.0);
        playlist[0].setJudul("Halo Dunia");
        System.out.println("Setelah diubah - Judul: " + playlist[0].getJudul() + ", Durasi: " + playlist[0].getDurasi() + " menit");
        System.out.println("(Atribut private hanya bisa diakses melalui getter/setter - Enkapsulasi)");
        System.out.println();
        
        // ===== DEMO POLYMORPHISM DENGAN ARRAY USER =====
        System.out.println(">>> DEMONSTRASI POLYMORPHISM DENGAN ARRAY USER:");
        User[] users = {admin, member};
        for (User user : users) {
            user.tampilkanAkses();
        }
        
        // ===== MENCOBA MENAMBAH LAGU LEBIH DARI KAPASITAS =====
        System.out.println("\n>>> MENCOBA MENAMBAH LAGU MELEBIHI KAPASITAS (10 LAGU):");
        admin.tambahLagu(playlist, "Matahari", "Fajar", 3.5);
        admin.tambahLagu(playlist, "Bulan", "Gilang", 4.2);
        admin.tambahLagu(playlist, "Pelangi", "Hana", 3.9);
        admin.tambahLagu(playlist, "Mentari", "Indah", 4.8);
        admin.tambahLagu(playlist, "Awan", "Joko", 3.0);
        admin.tambahLagu(playlist, "Angin", "Kiki", 2.5); // Akan gagal karena penuh
        
        System.out.println("\n================================================================");
        System.out.println("PROGRAM SELESAI DIJALANKAN");
        System.out.println("================================================================");
    }
}