package practice0;
import java.util.Scanner;
public class Task3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your grade: ");
		double grade = sc.nextDouble();
		
		if(grade>50 && grade<70) {
			System.out.println("bad");
		}else if(grade>70 && grade<90) {
			System.out.println("ok");
		}else {
			System.out.println("nice");
		}
	}
}
