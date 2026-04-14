package midterm_prep;

public class Lesson{
	private Time time;
	private Days days;
	
	public Lesson(Time time,Days days) {
		this.time = time;
		this.days = days;
	}
	
	public void printLesson() {
		System.out.println("Lesson is on" + days + " at" + time.show());
	}
	
	public static void main(String[] args) {
		Time t = new Time(10,20);
		Days d = Days.MON;
		Lesson l = new Lesson(t,d);
		
		l.printLesson();
	}
}