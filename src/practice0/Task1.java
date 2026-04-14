package practice0;
import java.util.Scanner;
public class Task1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter your name:");
		String name = sc.nextLine();
		
		String line = "-";
		line = line.repeat(name.length());
		
		System.out.println("+ " + line + " +");
		System.out.println("| " + name + " |");
		System.out.println("+ " + line + " +");
	}
}
