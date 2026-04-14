package lab2;

public class SavingsAccount extends Account{
	private double interestRate;
	
	public SavingsAccount(int accNumber, double balance,double interestRate){
		super(accNumber,balance);
		this.interestRate = interestRate;
	}
	
	public double getInterestRate() {
		return interestRate;
	}
	
	public void setInterestrate(double interestRate) {
		this.interestRate = interestRate;
	}
	
	public void addInterest() {
		double interest = getBalance() * interestRate/100;
		deposit(interest);
	}
	
	 @Override
	    public String toString() {
	        return "SavingsAccount{accNumber=" + getAccountNumber() +
	                ", balance=" + getBalance() +
	                ", interestRate=" + interestRate + "%}";
	    }
}
