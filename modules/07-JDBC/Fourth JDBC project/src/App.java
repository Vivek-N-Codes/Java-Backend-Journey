import java.sql.*;

public class App {
    public static void main(String[] args) throws Exception {
        Connection connect = null;
        Statement statement = null;

        try{
            connect = JDBCUtil.getConnection();
        }
        catch(Exception e){
            e.printStackTrace();
        }
        
        statement = connect.createStatement();

        String sql = "SELECT * FROM students";

        ResultSet rs = statement.executeQuery(sql);

        System.out.println("id" + " name" + " age");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getInt("age"));
        }

        


        try{
            rs.close();
            JDBCUtil.closeConnection(connect, statement);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}