package lab1;

public class Data {
	private double sum;
	private double max;
	private int count;
	
	public Data() {
		sum = 0.0;
		count = 0;
		max = 0.0;
	}
	public void add(double value) {
		sum+= value;
		if(count==0) {
			max = value;
		}else if(value>max) {
			max=value;
		}
		count++;
	}
	public double getAverage() {
		if(count==0) return 0.0;
		return sum/count;
	}
	public double getMaximum() {
		if(count==0) return 0.0;
		return max;
	}
}

