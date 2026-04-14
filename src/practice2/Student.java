package practice2;
import java.util.Scanner;
public class Student {
    private String name = "No name";
    private String id = "No id";
    private int yearOfStudy = 0;

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
  
    public void incrementYear() {
        yearOfStudy++;
    }

    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        
    	System.out.println("Enter name: ");
    	String name = sc.nextLine();

    	System.out.println("Enter id");
    	String id = sc.nextLine();
    	
    	System.out.println("Enter year:");
    	int yearOfStudy = sc.nextInt();
    	
    	Student s = new Student(name,id);
    	
    	s.incrementYear();
        System.out.println("Name: " + s.name);
        System.out.println("ID: " + s.getId());
       
    }
}

