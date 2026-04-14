package midterm_prep;
import java.util.ArrayList;
public class Manager extends Employee {
	
	public Manager(String name,double salary) {
		super(name,salary);
	}
	
	
	@Override
	public void work() {
		System.out.println(getName() + "is a amanager" + " and get" + getSalary());
	}
	
	public static void main(String[] args) {
		ArrayList<Employee> employees = new ArrayList<>();
		
		employees.add(new Employee("Zarina",1000));
		employees.add(new Employee("Erdauit",2000));
	
	for(Employee e : employees) {
		e.work();
	}
}
}
