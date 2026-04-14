package practice1;
import java.util.Scanner;
public class Task5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double balance = 0;
		System.out.println("Your current balance is: " + balance);
		
		double interest = 20.0;
		System.out.println("Enter your money: ");
		double money = sc.nextDouble();
		
		balance += money;
		double interestAmount = balance * interest / 100;
		balance += interestAmount;

		
		System.out.println("New balance: " + balance);
	}
}
