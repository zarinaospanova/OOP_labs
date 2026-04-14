package practice4;

public class Restaurant {
	
	private String name;
	
	public Restaurant(String name) {
		this.name = name;
	}
	public boolean servePizza(CanHavePizza eater) {
		System.out.println("Welcome to " + name + "!");
		eater.eatPizza();
		
		if(eater instanceof Person) {
			System.out.println("Payment processed successfully");
		}else {
			System.out.println("No payment needed for this customer");
		}
		
		return true;
	}
}
