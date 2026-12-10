import java.util.Scanner;

public class CRUD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Integer choice = 0;
        while (choice != 6) {
            System.out.print("\n === CRUD operations === \n");

            System.out.print("1. Insert record.\n");
            System.out.print("2. Read records.\n");
            System.out.print("3. Update record.\n");
            System.out.print("4. Delete record.\n");
            System.out.print("5.Search Student record.\n");
            System.out.print("6. exit\n");

            System.out.print("Select operation do you want to perform : ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // Create :
                    System.out.print("Enter id : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter name : ");
                    String name = sc.nextLine();
                    System.out.print("Enter age : ");
                    int age = sc.nextInt();

                    StudentDAO.createStudent(new Student(id, name, age));
                    break;

                case 2:
                    // Read :
                    StudentDAO.readStudentRecords();
                    break;

                case 3:
                    // Update :
                    System.out.print("Enter Student id to update : ");
                    int student_id = sc.nextInt();
                    int result = StudentDAO.readStudentInfo(student_id);
                    if (result == 1) {
                        System.out.println("1. name");
                        System.out.println("2. age");
                        System.out.print("Select which field you want to update : ");
                        int ch = sc.nextInt();
                        switch (ch) {
                            case 1:
                                System.out.print("Enter new name : ");
                                String student_name = sc.next();
                                StudentDAO.updateStudent(student_id, student_name);
                                break;

                            case 2:
                                System.out.print("Enter new age : ");
                                int student_age = sc.nextInt();
                                StudentDAO.updateStudent(student_id, student_age);
                                break;

                            default:
                                System.out.println("Please select valid choice.");
                        }
                    }
                    break;

                case 4:
                    // Delete :
                    System.out.print("Enter id to Delete Record : ");
                    int id1 = sc.nextInt();
                    StudentDAO.readStudentInfo(id1);
                    System.out.print("Do you want to delete this record : (yes - 1 | no - 0) ");
                    int ch = sc.nextInt();
                    if(ch == 1){
                        StudentDAO.deleteStudent(id1);
                    }else{
                        System.out.println("Record not deleted.");
                    }
                    break;

                case 5:
                    System.out.print("Enter id to search student Record : ");
                    int id2 = sc.nextInt();
                    StudentDAO.searchStudent(id2);  
                    break;
                case 6:
                    System.out.println("Exited from the app...!");
                    break;

                default:
                    System.out.println("Enter valid choice.");
            }
        }
        sc.close();
    }
}
