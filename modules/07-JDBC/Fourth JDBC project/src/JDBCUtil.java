import java.sql.*;

public class JDBCUtil {
    public static Connection getConnection() throws Exception {

        // 1. Load & Register Driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2. Create Connection
        String url = "jdbc:mysql://localhost:3306/jdbc_demo";
        String user = "root";
        String pass = "root123";

        Connection connect = DriverManager.getConnection(url, user, pass);

        return connect;
    }

    public static void closeConnection(Connection connect, Statement statement) {
        
        // Close Resources
        try {
            statement.close();
            connect.close();
        } catch (Exception e) {
           e.printStackTrace();
        }
    }
}
