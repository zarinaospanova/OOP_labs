package midterm_prep;
import java.util.Scanner;
public class Book {
	private String title;
	private double price;
	
	public Book() {
		
	};
	public Book(String title) {
		this.title = title;
	}
	
	public Book(String title,double price) {
		this.title= title;
		this.price = price;
	}
	
	public void printInfo() {
		
	}
	public void printInfo(double price) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter yes or no");
		String answer = sc.nextLine();
		
		if(answer.equals("yes")) {
			System.out.println("Price:" + price);
		}else {
			System.out.print("Price is hidden!");
		}
	}
	
	public static void main(String args[]) {
		Book b = new Book("Little Prince",3000);
		b.printInfo(3000);
	}
}
