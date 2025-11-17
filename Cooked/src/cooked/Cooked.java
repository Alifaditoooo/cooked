package cooked;

import java.util.ArrayList;
import java.util.List;


public class Cooked {

   
    private static LayananResep layanan = new LayananResep();

    /**
     * Method main ini digunakan khusus untuk TES KONEKSI DATABASE
     */
    public static void main(String[] args) {
        
        System.out.println("--- MULAI TES KONEKSI DATABASE ---");
        System.out.println("Memastikan koneksi ke database berhasil...");
        
        // Coba 'register' user baru ke database
        System.out.println("\n[TES] Registrasi user 'tes_user_db' ke MySQL...");
        // (Gunakan username baru agar tidak bentrok)
        layanan.register("tes_user_db", "pass123");

        // Coba 'login' dari database
        System.out.println("[TES] Login sebagai 'tes_user_db' dari MySQL...");
        boolean loginSukses = layanan.login("tes_user_db", "pass123");

        if (loginSukses) {
            
            // Siapkan data resep
            System.out.println("[TES] Menyiapkan data untuk 'Nasi Goreng (SQL)'...");
            String judul = "Nasi Goreng (SQL)";
            String deskripsi = "Resep ini disimpan di database MySQL.";
            
            List<String> daftarBahan = new ArrayList<>();
            daftarBahan.add("1 piring Nasi (dari DB)");
            daftarBahan.add("1 Telur (dari DB)");

            List<String> langkahLangkah = new ArrayList<>();
            langkahLangkah.add("Panaskan wajan.");
            langkahLangkah.add("Masukkan semua bahan.");
            
            // Panggil 'buatResep' versi BARU
            System.out.println("[TES] Memanggil layanan.buatResep() (versi SQL)...");
            // Kita kirim 'null' untuk parameter fileGambar
            layanan.buatResep(judul, deskripsi, daftarBahan, langkahLangkah, null);

            // Coba 'get' resep dari database
            System.out.println("\n[VERIFIKASI] Mengambil semua resep dari database...");
            List<Resep> resepDariDb = layanan.getSemuaResep();
            
            System.out.println("Jumlah resep di database: " + resepDariDb.size());

            if (!resepDariDb.isEmpty()) {
                System.out.println("Data resep yang berhasil diambil dari DB:");
                // Tampilkan resep pertama yang ada di database
                resepDariDb.get(0).tampilkan();
            } else {
                System.out.println("[GAGAL] Tidak ada resep yang ditemukan di database.");
            }

        } else {
            System.out.println("[GAGAL] Tes dihentikan karena login tidak berhasil.");
        }

        System.out.println("\n--- TES SELESAI ---");
        System.out.println(">>> SEKARANG, CEK phpMyAdmin ANDA! <<<");
        System.out.println(">>> Pastikan 'tes_user_db' ada di tabel 'users' <<<");
        System.out.println(">>> Pastikan 'Nasi Goreng (SQL)' ada di tabel 'resep' <<<");
    }
}