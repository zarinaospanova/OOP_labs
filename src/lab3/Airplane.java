package lab3;

public class Airplane implements Flyable{
	private String model;
	
	public Airplane(String model) {
		this.model = model;
	}
	
	@Override
	public void fly() {
		System.out.println("Airplane" + model +  " is flying with emgines");
	}
}

