package practice0;
import java.util.Scanner;
public class Task2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a: ");
		double a = sc.nextDouble();
		
		System.out.println("Perimeter: " + 4*a);
		System.out.println("Area: " + a*a);
		System.out.println("Dioganal: " + Math.sqrt(2)*a);
	}
}
