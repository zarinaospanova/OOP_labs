package lab2;

public class CheckingAccount extends Account{
	private int transactionCount;
	private static final int FREE_TRANSACTIONS = 3;
	private static final double TRANSACTION_FEE = 0.02;
	
	public CheckingAccount(int accNumber,double balance) {
		super(accNumber,balance);
		this.transactionCount = 0;
	}
	
	@Override
	public void deposit(double sum) {
		if(sum>0) {
			super.deposit(sum);
			transactionCount ++;
		}
	}
	
	@Override
	public void withdraw(double sum) {
		if(sum > 0 && sum <= getBalance()) {
			super.withdraw(sum);
			transactionCount++;
		}
	}
	
	public void deductFee() {
		if(transactionCount > FREE_TRANSACTIONS) {
			int extraTransactions = transactionCount - FREE_TRANSACTIONS;
			double totalFee = extraTransactions * TRANSACTION_FEE;
			if(totalFee <= getBalance()) {
				super.withdraw(totalFee);
			}
		}
		transactionCount = 0;
	}
	
	public int getTransactionCount() {
		return transactionCount;
	}
	
	@Override
    public String toString() {
        return "CheckingAccount{accNumber=" + getAccountNumber() +
                ", balance=" + getBalance() +
                ", transactionCount=" + transactionCount + "}";
    }
}
