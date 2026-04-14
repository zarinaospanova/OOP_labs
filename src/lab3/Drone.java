package lab3;

public class Drone implements Flyable{
	private String code;
	
	public Drone(String code) {
		this.code = code;
	}
	
	@Override
	public void fly() {
		System.out.println("Drone" + code + " is flying with propellers");
	}
}
