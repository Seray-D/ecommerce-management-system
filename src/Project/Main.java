package Project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            // JDBC sürücüsünü yükle
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC sürücüsü başarıyla yüklendi.");

            // Veritabanına bağlan
            String url = "jdbc:mysql://localhost:3306/trendyol_db";
            String username = "root";
            String password = "S7300#jqer";
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Veritabanına başarıyla bağlandı.");

            // Bağlantıyı kapat
            connection.close();
            System.out.println("Veritabanı bağlantısı kapatıldı.");
        } catch (ClassNotFoundException e) {
            System.out.println("Hata: JDBC sürücüsü bulunamadı: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Hata: Veritabanı bağlantısı kurulurken bir sorun oluştu: " + e.getMessage());
        }
    }
}
