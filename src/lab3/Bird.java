package lab3;

public class Bird implements Flyable{
	private String name;
	
	public Bird(String name){
		this.name = name;
	}
	
	@Override
	public void fly() {
		System.out.println(name + " is flying with wings");
	}
}
