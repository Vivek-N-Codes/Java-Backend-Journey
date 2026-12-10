import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class App2 {
    public static void main(String[] args) {
        Connection connect = null;
        PreparedStatement statement = null;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter id : ");
        Integer id = sc.nextInt();

        String sql = "UPDATE students SET id = ? WHERE name = 'Suraj'";

        try {
            connect = JDBCUtil.getConnection();
            statement = connect.prepareStatement(sql);

            statement.setInt(1, id);

        } catch (Exception e) {
            e.printStackTrace();
        }

        Integer rowsAffected = null;
        try{
            rowsAffected = statement.executeUpdate();
        }
        catch(SQLException e){
            e.printStackTrace();
        }

        if(rowsAffected == 0){
            System.out.println("Something went wrong !!");
        }
        else{
            System.out.println("Record updated Successfully.");
        }


        try{
            sc.close();
            JDBCUtil.closeConnection(connect, statement);
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
