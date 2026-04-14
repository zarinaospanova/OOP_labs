package practice1;
import java.util.Scanner;
public class Task3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a number: ");
		double number = sc.nextDouble();
		
		if(number>49.4 && number<54.5) {
			System.out.println("D");
		}else if(number>54.4 && number<59.5) {
			System.out.println("D+");
		}else if(number>59.4 && number<64.5) {
			System.out.println("C-");
		}else if(number>64.4 && number<69.5) {
			System.out.println("C");
		}else if(number>69.4 && number<74.5) {
			System.out.println("C+");
		}else if(number>74.4 && number<79.5) {
			System.out.println("B-");
		}else if(number>79.4 && number<84.5) {
			System.out.println("B");
		}else if(number>84.4 && number<90.5) {
			System.out.println("B+");
		}else if(number>90.4 && number<94.5) {
			System.out.println("A-");
		}else {
			System.out.println("A");
		}
	}
}

