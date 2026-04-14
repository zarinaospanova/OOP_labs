package practice1;
import java.util.Scanner;
public class Task4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a: ");
		double a = sc.nextDouble();
		double b = sc.nextDouble();
		double c = sc.nextDouble();
		
		double D = b * b - 4 * a * c;
		
		double sqrtD = Math.sqrt(D);
		if(D<0) {
			System.out.println("Error");
		}else {
			double x1 = ((-1)*b + sqrtD)/(2*a);
			double x2 = ((-1)*b - sqrtD)/(2*a);
			System.out.println("x1 = " + x1);
			System.out.println("x2 = " + x2);
		}
	}
}
