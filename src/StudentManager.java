import java.util.ArrayList;
import java.util.HashMap;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();
    HashMap<Integer, Student> studentMap = new HashMap<>();
    void addStudent(Student student){
        students.add(student);
        studentMap.put(student.id, student);
        System.out.println("Student added sucessfully..");

    }

    void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No students found..");
            return;
        }
        for(Student s : students){
            s.display();
        }
    }
    void searchStudent(int id){
        Student student  = studentMap.get(id);
        if(student != null){
            student.display();
        } else {
            System.out.println("Student not found..");
        }
    }
    void saveToFile(){
        try{
            FileWriter writer = new FileWriter("students.txt");
             for (Student s : students) {
                 writer.write(s.id + "," + s.name + "," + s.mark + "" +
                         "\n");
             }
             writer.close();
            System.out.println("Data saved successfully!");
             } catch (IOException e){
            System.out.println("Error while saving file..");
        }
    }

    void loadFromFile(){
        try{
            File file = new File("students.txt");
            Scanner fileScanner = new Scanner(file);
            while(fileScanner.hasNextLine()){
                String line = fileScanner.nextLine();
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int mark = Integer.parseInt(data[2]);
                Student student = new Student(id, name, mark);
                students.add(student);
                studentMap.put(id, student);
            }
            fileScanner.close();

        }catch (FileNotFoundException e){
            System.out.println("File not found..");
        }
    }
    void deleteStudent(int id){
        Student student = studentMap.get(id);
        if(student != null){
            students.remove(student);
            studentMap.remove(id);
            System.out.println("Student deleted successfully!");
        }else{
            System.out.println("Student not found.");
        }
    }
    void updateStudent(int id, int newMark){
        Student student = studentMap.get(id);
        if(student != null){
            student.mark = newMark;
            System.out.println("Student mark updated successfully!");
        } else {
            System.out.println("Student not found");
        }
    }
}
