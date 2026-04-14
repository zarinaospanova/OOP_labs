package lab1;
import java.util.ArrayList;
import practice2.Student;

public class GradeBook {

    private Course course;
    private ArrayList<Student> students;
    private ArrayList<Integer> grades;

    public GradeBook(Course course) {
        this.course = course;
        students = new ArrayList<>();
        grades = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
        grades.add(0);
    }

    public void setGrade(int index, int grade) {
        grades.set(index, grade);
    }

    public void displayMessage() {
        System.out.println("Welcome to the grade book for " + course.getName());
    }

    public void displayGradeReport() {
        double avg = classAverage();

        int min = minGradeIndex();
        int max = maxGradeIndex();

        System.out.println("\nClass average is " + avg);
        System.out.println("Lowest grade is " + grades.get(min)
                + " (" + students.get(min).getName() + ")");
        System.out.println("Highest grade is " + grades.get(max)
                + " (" + students.get(max).getName() + ")\n");

        System.out.println("Grades distribution:");
        barChart();
    }

    private double classAverage() {
        int sum = 0;
        for (int g : grades) sum += g;
        return grades.size() == 0 ? 0 : (double) sum / grades.size();
    }

    private int minGradeIndex() {
        int min = 0;
        for (int i = 1; i < grades.size(); i++) {
            if (grades.get(i) < grades.get(min)) min = i;
        }
        return min;
    }

    private int maxGradeIndex() {
        int max = 0;
        for (int i = 1; i < grades.size(); i++) {
            if (grades.get(i) > grades.get(max)) max = i;
        }
        return max;
    }

    
    private void barChart() {

        for (int start = 0; start <= 90; start += 10) {
            int end = start + 9;
            System.out.printf("%02d-%02d: ", start, end);

            int count = 0;
            for (int g : grades) {
                if (g >= start && g <= end) count++;
            }

            printStars(count);
            System.out.println();
        }

        System.out.print("100:   ");
        int count100 = 0;
        for (int g : grades) {
            if (g == 100) count100++;
        }
        printStars(count100);
        System.out.println();
    }

    private void printStars(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print("*");
        }
    }

    public int size() {
        return students.size();
    }

    public Student getStudent(int index) {
        return students.get(index);
    }
}
