package lab1;

import java.util.Scanner;
import practice2.Student;

public class GradeBookTest {
    public static void main(String[] args) {

        Course course = new Course("CS101", "OOP", 5, "None");
        GradeBook gb = new GradeBook(course);

        gb.addStudent(new Student("Zarina", "1"));
        gb.addStudent(new Student("Sultan", "2"));
        gb.addStudent(new Student("Ali", "3"));
        gb.addStudent(new Student("Dana", "4"));
        gb.addStudent(new Student("Aruzhan", "5"));

        gb.displayMessage();

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < gb.size(); i++) {
            System.out.print(gb.getStudent(i).getName() + ": ");
            int grade = sc.nextInt();
            gb.setGrade(i, grade);
        }

        gb.displayGradeReport();
        sc.close();
    }
}
