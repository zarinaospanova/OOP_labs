package practice3;
import java.util.Scanner;
import java.util.Vector;
public class Main2 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		Vector <Person> people = new Vector<>();
		
		while(true) {
			System.out.println("\n1 - Add Student" );
			System.out.println("2 - Show all" );
			System.out.println("3 - Add Staff");
			System.out.println("0 - Exit" );
			System.out.println("Choose: " );
			
			if(!sc.hasNextInt()) {
				System.out.println("Please enter a number: ");
				sc.next();
				continue;
			}
			
			int choice = sc.nextInt();
			sc.nextLine();
			
			if(choice == 0) break;
			
			else if(choice == 1) {
				System.out.println("Enter Name: ");
				String name = sc.nextLine();
				
				System.out.println("Enter Address: ");
				String address = sc.nextLine();
				
				System.out.println("Enter Program: ");
				String program = sc.nextLine();
				
				System.out.println("Enter Year: ");
				if(!sc.hasNext()) {
					System.out.println("Year must be a number");
					sc.next();
					continue;
				}
				int year = sc.nextInt();
				
				
				System.out.println("Fee: ");
				if(!sc.hasNextDouble()) {
					System.out.println("Fee must be a number");
					sc.next();
					continue;
				}
				double fee = sc.nextDouble();
				sc.nextLine();
				
				people.add(new Student(name,address,program,year,fee));
				System.out.println("Staff added! ");
				}
			else if(choice == 3) {
				System.out.println("Enter Name: ");
				String name = sc.nextLine();
				
				System.out.println("Enter Address: ");
				String address = sc.nextLine();
				
				System.out.println("Enter School: ");
				String school = sc.nextLine();
				
				
				System.out.println("Enter Pay: ");
				if(!sc.hasNextDouble()) {
					System.out.println("Pay must be a number");
					sc.next();
					continue;
				}
				double pay = sc.nextDouble();
				sc.nextLine();
				
				people.add(new Staff(name,address,school,pay));
				System.out.println("Student added! ");
				}
				else if(choice == 2) {
					if(people.isEmpty()) {
						System.out.println("No students");
					}
					else {
						for(Person p : people) {
							System.out.println(p);
						}
					}
				}
				else {
					System.out.println("Wrong choice!");
				}
			}
		}
	}

