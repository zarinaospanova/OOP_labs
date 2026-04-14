package practice0;

public class Loops {
	public static void main(String[] args) {
		
		int i  = 1;
		while(i <= 5) {
			System.out.println(i);
			i++;
		}
		
		
		
		do {
			System.out.println(i);
			i++;
		} while(i <= 5);
		
		
		for(int j=1; j<=10; j++) {
			System.out.println(i);
			
			if(i == 5) break;
		}
	}
}
