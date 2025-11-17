/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cooked;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi{
    
    
    
    // Nanti ganti "localhost" dengan IP Server Anda saat presentasi
    private static final String IP_SERVER = "localhost"; 
    private static final String NAMA_DATABASE = "db_cooked";
    
    // User & pass default XAMPP. Ganti jika Anda membuatnya di phpMyAdmin
    private static final String USER = "root";
    private static final String PASSWORD = ""; 
    // --- ------------------------------ ---
    
    
    private static final String URL = "jdbc:mysql://" + IP_SERVER + ":3306/" + NAMA_DATABASE;
    private static Connection koneksi;

    /**
     * Method untuk mendapatkan koneksi ke database.
     */
    public static Connection getKoneksi() {
        if (koneksi == null) {
            try {
                // 1. Daftarkan Driver
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                
                // 2. Buat Koneksi
                koneksi = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Koneksi ke database " + NAMA_DATABASE + " berhasil!");
                
            } catch (SQLException e) {
                System.out.println("GAGAL KONEK KE DATABASE: " + e.getMessage());
                // (Tambahkan pesan error untuk LAN nanti di sini)
            }
        }
        return koneksi;
    }
}
