package practice0;
import java.util.Scanner;
public class Task5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double balance = 0;
		double interest = 20;
		System.out.println("Enter your money: ");
		double money = sc.nextDouble();
		balance += money;
		double costInterest = balance * interest/100;
		balance += costInterest;
		
		System.out.print(balance);
	}
}
