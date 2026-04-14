package lab1;
import java.util.Scanner;
public class Analyzer {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Data data = new Data();
		
		while(true) {
			System.out.println("Enter number (Q to quit): ");
			String input = sc.next();
			
			if(input.equals("Q") || input.equals("q")) {
				break;
			}
			
			try {
                double value = Double.parseDouble(input);
                data.add(value);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!");
            }
		}
		System.out.println("Average: " + data.getAverage());
		System.out.println("Maximum: " + data.getMaximum());
	}
}

