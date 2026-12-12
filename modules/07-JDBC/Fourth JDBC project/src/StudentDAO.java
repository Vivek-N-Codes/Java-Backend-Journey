import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    public static void createStudent(Student s) {
        String sql = "INSERT INTO students(id, name, age) VALUES(?, ?, ?)";
        try (
                Connection connect = JDBCUtil.getConnection();
                PreparedStatement statement = connect.prepareStatement(sql);) {

            statement.setInt(1, s.getId());
            statement.setString(2, s.getName());
            statement.setInt(3, s.getAge());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Record Inserted Successfully.");
            } else {
                System.out.println("Something went wrong !!");
            }
        } catch (SQLException e) {
            System.out.println("Insertion failed ! Please try again.");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void readStudentRecords() {
        String sql = "SELECT * FROM students";

        try (
                Connection connect = JDBCUtil.getConnection();
                PreparedStatement statement = connect.prepareStatement(sql);
                ResultSet rs = statement.executeQuery();) {

            System.out.printf("%-10s %-20s %-10s%n",
                    "ID", "NAME", "AGE");

            System.out.println("----------------------------------------");

            while (rs.next()) {

                System.out.printf("%-10d %-20s %-10d%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"));
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed !!");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(int id, String name) {
        String sql = "UPDATE students SET name = ? WHERE id = ?";
        try (
                Connection connect = JDBCUtil.getConnection();
                PreparedStatement statement = connect.prepareStatement(sql);) {

            statement.setString(1, name);
            statement.setInt(2, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Record Updated Successfully.");
            } else {
                System.out.println("Something went wrong !!");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed !!");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(int id, int age) {
        String sql = "UPDATE students SET age = ? WHERE id = ?";
        try (
                Connection connect = JDBCUtil.getConnection();
                PreparedStatement statement = connect.prepareStatement(sql);) {

            statement.setInt(1, age);
            statement.setInt(2, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Record Updated Successfully.");
            } else {
                System.out.println("Something went wrong !!");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed !!");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id = ?";

        try (
                Connection connect = JDBCUtil.getConnection();
                PreparedStatement statement = connect.prepareStatement(sql);) {

            statement.setInt(1, id);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Record Deleted Successfully.");
            } else {
                System.out.println("Something went wrong !!");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed !!");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int readStudentInfo(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (
                Connection connect = JDBCUtil.getConnection();
                PreparedStatement statement = connect.prepareStatement(sql);) {

            statement.setInt(1, id);

            try (ResultSet rs = statement.executeQuery();) {
                if (rs.next()) {
                    System.out.printf("%-10s %-20s %-10s%n",
                            "ID", "NAME", "AGE");

                    System.out.println("-----------------------------------------");
                    System.out.printf("%-10d %-20s %-10d%n",
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getInt("age"));

                    return 1;
                } else {
                    System.out.println("Student Record not found.");
                    return 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Student record not found.");
            System.out.println(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static void searchStudent(int id) {
        readStudentInfo(id);
    }
}
