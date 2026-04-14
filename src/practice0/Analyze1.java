package practice0;
import java.util.Scanner;
public class Analyze1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Data1 data = new Data1();
		
		while(true) {
			System.out.println("enter number and q");
			String input = sc.next();
			
			if(input.equals("Q") || input.equals("q")) {
				break;
			}
			try {
				double value = Double.parseDouble(input);
				data.add(value);
			}catch(NumberFormatException e) {
				System.out.println("error");
			}
		}
		System.out.println("Average: " + data.getAverage());
		System.out.println("Maximum: " + data.getMax());
	}
}
