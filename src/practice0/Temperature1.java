package practice0;
import java.util.Scanner;
public class Temperature1 {

	private double value;
	private char scale;
	
	public Temperature1() {
		value = 0;
		scale = 'C';
	}
	public Temperature1(double value) {
		this.value = value;
		this.scale = 'C';
	}
	public Temperature1(char scale) {
		this.value = 0;
		this.scale = scale;
	}
	public Temperature1(double value,char scale) {
		this.value = value;
		this.scale = scale;
	}
	public double getC() {
		if(scale == 'C') {
			return value;
		}
		else {
			return 5 * (value-32)/9;
		}
	}
	public double getF() {
		if(scale == 'F') {
			return value;
		}
		else {
			return (9*value)/5+32;
		}
	}
	
	public void setValue(double value) {
		this.value = value;
	}
	public void setScale(char scale) {
		this.scale = scale;
	}
	public void SetValueScale(double value,char scale) {
		this.value = value;
		this.scale = scale;
	}
	public char getScale() {
		return scale;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("value");
		double value = sc.nextDouble();
		
		System.out.println("scale");
		char scale = sc.next().charAt(0);
		
		Temperature1 temp = new Temperature1(value,scale);
	}
}
