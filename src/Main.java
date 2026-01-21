import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();

        System.out.println("Enter Name:");
        String name = sc.next();

        System.out.println("Enter Department:");
        String dept = sc.next();

        System.out.println("Enter Marks:");
        int marks = sc.nextInt();

        Student s = new Student(id, name, dept, marks);
        dao.addStudent(s);
    }
}
    

