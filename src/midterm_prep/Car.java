package midterm_prep;

import java.util.Objects;

public class Car {
	private String brand;
	private int year;
	
	public Car(String brand,int year) {
		this.brand = brand;
		this.year = year;
	}
	
	public String getBrand() {
		return brand;
	}
	
	public int getYear() {
		return year;
	}
	@Override
	public String toString() {
		return "Car{brand='" + brand + "', year=" + year + "}";
	}
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj) return true;
		if(obj ==null || getClass() != obj.getClass());
		
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(brand,year);
	}
}
