package banking.persistence;
import java.sql.*;
public final class DatabaseConnection { private DatabaseConnection(){} 
    public static Connection getConnection() throws SQLException {
        String url=System.getenv().getOrDefault("DB_URL","jdbc:mysql://localhost:3306/group5_banking?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Africa/Nairobi");
        String user=System.getenv().getOrDefault("DB_USER","bankuser");
        String pass=System.getenv().getOrDefault("DB_PASSWORD","bankpass123");
        return DriverManager.getConnection(url,user,pass);} 
}
