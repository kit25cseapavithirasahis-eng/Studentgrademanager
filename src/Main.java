import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        manager.loadFromFile();
         int choice;
         do{
             System.out.println("\n======Student Grade Manager======");
             System.out.println("1. Add student");
             System.out.println("2. View students");
             System.out.println("3. Search Student");
             System.out.println("4. Delete Student");
             System.out.println("5. Update Student");
             System.out.println("6. Exit");
             System.out.println("Enter your Choice: ");

             choice = sc.nextInt();
             switch(choice){
                 case 1:
                     System.out.println("Enter Student ID : ");
                     int id = sc.nextInt();
                     sc.nextLine();
                     System.out.println("Enter Student Nmae : ");
                     String name = sc.nextLine();
                     System.out.println("Enter Student Mark : ");
                     int mark = sc.nextInt();

                     Student student = new Student(id, name, mark);
                     manager.addStudent(student);
                     break;
                 case 2:
                     manager.viewStudents();
                     break;
                 case 3:
                     System.out.println("Enter Student ID to search : ");
                     int searchId = sc.nextInt();
                     manager.searchStudent(searchId);
                     break;
                 case 4:
                     System.out.println("Enter Student Id to delete: ");
                     int deleteId = sc.nextInt();
                     manager.deleteStudent(deleteId);
                     break;
                 case 5:
                     System.out.println("Enter student ID:");
                     int updatedId = sc.nextInt();
                     System.out.println("Enter New mark: ");
                     int newMark = sc.nextInt();
                     manager.updateStudent(updatedId,newMark);
break;           case 6:
                     manager.saveToFile();
                     System.out.println("Thank You..!");
                     return;
                 default:
                     System.out.println("Invalid choice..!");
             }
         } while (choice != 3);
         sc.close();
    }
}
