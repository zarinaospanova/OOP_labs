package midterm_prep;

public class ExcellentStudent extends Student{
	
	public ExcellentStudent(String name,double grade) {
		super(name,grade);
	}
	
	@Override
	public void show() {
		System.out.println(this.name + " is best student");
	}
	
	public static void main(String[] args) {
		ExcellentStudent s = new ExcellentStudent("Zarina",98.00);
		
		s.show();
	}
}