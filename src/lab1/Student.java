package lab1;

public class Student {
	enum StudyMode{
		ONLINE,OFFLINE
	}
	
	static int totalStudents = 0;
	static final String university = "KBTU";
	private final int id;
	private final StudyMode mode;
	
	private String name;
	private int age;
	
	{
		totalStudents++;
	}
	
	public Student(String name,int id,StudyMode mode) {
		this(name,id,mode,18);
	}
	
	public Student(String name,int id,StudyMode mode, int age) {
		this.name = name;
		this.id = id;
		this.mode = mode;
		this.age = age;
	}
	
	public int getId() {
		return id;
	}
	public StudyMode getMode() {
		return mode;
	}
	
	public void printInfo() {
		System.out.println(name);
	}
	public void printInfo(String msg) {
		System.out.println(msg + ":" + name);
	}
	
	public static void main(String[] args) {
		Student s1 = new Student("Zarina",1,StudyMode.ONLINE);
		Student s2 = new Student("Sultan",2,StudyMode.OFFLINE,19);
		
		s1.printInfo();
		s2.printInfo("Student name ");
		
		System.out.println("Total students: " + totalStudents);
	}
}
