package practice0;

import java.util.Scanner;

public class Scaner {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Name: ");
		String name = sc.nextLine();
		
		System.out.print("Age: ");
		int age = sc.nextInt();
		
		System.out.println("Hello," + name + "You are " + age + "years old.");
	}
}

/*
nextInt() — int
nextLong() — long
nextDouble() — double
next() — слово до пробела
nextLine() — вся строка целиком
*/