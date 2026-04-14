package lab1;
import java.util.Scanner;
public class Temperature {

    
    private double value;
    private char scale; 

    // 1) default constructor (0 Celsius)
    public Temperature() {
        value = 0;
        scale = 'C';
    }

    // 2) constructor with value only (Celsius by default)
    public Temperature(double value) {
        this.value = value;
        this.scale = 'C';
    }

    // 3) constructor with scale only (0 degrees)
    public Temperature(char scale) {
        this.value = 0;
        this.scale = scale;
    }

    // 4) constructor with value and scale
    public Temperature(double value, char scale) {
        this.value = value;
        this.scale = scale;
    }

    // return temperature in Celsius
    public double getCelsius() {
        if (scale == 'C') {
            return value;
        } else {
            return 5 * (value - 32) / 9;
        }
    }

    // return temperature in Fahrenheit
    public double getF() {
    	if(scale=='F') {
    		return value;
    	}
    	else {
    		return 9/(value-32)*5;
    	}
    }
    

    // set only value
    public void setValue(double value) {
        this.value = value;
    }

    // set only scale
    public void setScale(char scale) {
        this.scale = scale;
    }

    // set both value and scale
    public void setValueAndScale(double value, char scale) {
        this.value = value;
        this.scale = scale;
    }

    // return scale
    public char getScale() {
        return scale;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature value: ");
        double value = sc.nextDouble();

        System.out.print("Enter scale (C or F): ");
        char scale = sc.next().charAt(0);

        Temperature temp = new Temperature(value, scale);

        System.out.println("\n--- Result ---");
        System.out.println("Celsius: " + temp.getCelsius());
        System.out.println("Fahrenheit: " + temp.getFahrenheit());
    }
}
