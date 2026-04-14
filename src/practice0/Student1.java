package practice0;

public class Student1{
	enum StudyMode{
		ONLINE,OFFLINE;
	}
	static int totalStudents;
	private final int id;
	private final StudyMode mode;
	private String name;
	private int age;
	
	{
		totalStudents++;
	}
	public Student1(String name,int id, StudyMode mode) {
		this(name,id,mode,18);
	}
	public Student1(String name,int id,StudyMode mode,int age) {
		this.name = name;
		this.age = age;
		this.id = id;
		this.mode = mode;
	}
	public 
}
