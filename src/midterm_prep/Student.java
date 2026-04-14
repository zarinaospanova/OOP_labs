package midterm_prep;

public class Student{
	protected String name;
	private double grade;
	
	public Student(String name,double grade){
		this.name = name;
		this.grade = grade;
	}
	
	public void show() {
		System.out.println("name: " + this.name + "grade: " + this.grade);
	}
}