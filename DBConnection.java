
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/library_book_db";
        String username = "root";
        String password = "root";

        return DriverManager.getConnection(url, username, password);
    }
}
