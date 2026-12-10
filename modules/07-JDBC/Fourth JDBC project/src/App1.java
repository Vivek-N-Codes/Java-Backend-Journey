import java.sql.*;
import java.util.Scanner;

public class App1 {
    public static void main(String[] args) {
        Connection connect = null;
        PreparedStatement pStatement = null;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your id : ");
        Integer id = sc.nextInt();

        System.out.println("Enter your name : ");
        String name = sc.next();

        System.out.println("Enter your age : ");
        Integer age = sc.nextInt();

        try {
            connect = JDBCUtil.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // create statement

        String sql = "INSERT INTO students VALUES(?, ?, ?)";
        try {
            pStatement = connect.prepareStatement(sql);

            pStatement.setInt(1, id);
            pStatement.setString(2, name);
            pStatement.setInt(3, age);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Execute

        Integer rowsAffected = null;
        try {
            rowsAffected = pStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if(rowsAffected == 0){
            System.out.println("Something went wrong !!");
        }
        else{
            System.out.println("Data Inserted Successfully.");
        }

        // Close Resource

        try {
            sc.close();
            JDBCUtil.closeConnection(connect, pStatement);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
