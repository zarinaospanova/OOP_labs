package practice0;

public class Data1 {
	private double max;
	private double sum;
	private int count;
	
	public Data1() {
		max = 0.0;
		sum = 0.0;
		count = 0;
	}
	public void add(double value) {
		sum += value;
		if(count==0) {
			max = value;
		}else if(value>max) {
			max = value;
		}
	}
	public double getAverage() {
		if(count==0) return 0.0;
		return sum/count;
	}
	public double getMax() {
		if(count==0) return 0.0;
		return max;
	}
}



