package midterm_prep;

public class Time{
	private int h;
	private int m;
	
	public Time(int h,int m){
		this.h = h;
		this.m = m;
	}
	
	public String show() {
		return String.format("%02d:%02d",h,m);
	}
}