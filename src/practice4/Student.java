package practice4;

public class Student extends Person implements CanHavePizza,CanHaveLaptop,CanHaveParty,Movable{
	
	private String university;
	private double gpa;
	
	public Student(String name,int age,String university,double gpa) {
		super(name,age);
		this.university = university;
		this.gpa = gpa;
	}
	
	@Override
	public void eatPizza() {
		System.out.println(name + " is eating pizza");
	}
	
	@Override
	public void takeLaptop() {
		System.out.println(name + " is taking laptop");
	}
	
	@Override
	public void dance() {
		System.out.println(name + " is dancing at the party");
	}
	
	@Override
	public void move() {
		System.out.println(name + " is walking to the university");
	}
	
	@Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age +
                ", university='" + university + "', gpa=" + gpa + "}";
    }
}
