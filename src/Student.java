public class Student {
    int id;
    String name;
    int mark;
    Student(int id, String name, int mark){
        this.id = id;
        this.name = name;
        this.mark = mark;
    }
    void display(){
        System.out.println("ID : " + id);
        System.out.println("Name : " + name);
        System.out.println("Mark : " + mark);

        System.out.println("-----------------------------------");
    }
}
