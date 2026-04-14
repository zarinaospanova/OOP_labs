package practice0;
import java.util.Scanner;
public class Task6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the string: ");
		String str = sc.next();
		
		boolean bool = true;
		for(int i=0;i<str.length()/2;i++) {
			if(str.charAt(i) != str.charAt(str.length()-1-i)) {
				bool = false;
				break;
			}
		}
		if(bool) {
			System.out.println("yes");
		}else {
			System.out.println("no");
		}
	}
}
