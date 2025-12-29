import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    // URL for XAMPP MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/transport_db";
    private static final String USER = "root"; 
    private static final String PASS = ""; 

    public static Connection getConnection() throws Exception {
        // This is the MySQL Driver
        Class.forName("com.mysql.cj.jdbc.Driver"); 
        return DriverManager.getConnection(URL, USER, PASS);
    }
}