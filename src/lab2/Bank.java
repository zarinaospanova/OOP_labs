package lab2;
import java.util.Vector;
public class Bank {
	private Vector<Account> accounts;
	
	public Bank() {
		accounts = new Vector<>();
	}
	
	public void openAccount(Account account) {
		if(account != null) {
			accounts.add(account);
		}
	}
	
	public void closeAccount(int accountNumber) {
		accounts.removeIf(account -> account.getAccountNumber() == accountNumber);
	}
	
	public Account findAccount(int accountNumber) {
		for(Account account : accounts) {
			if(account.getAccountNumber() == accountNumber) {
				return account;
			}
		}
		return null;
	}
	
	public void update() {
		for(Account account : accounts) {
			if(account instanceof SavingsAccount) {
				((SavingsAccount)account).addInterest();
			}else if(account instanceof CheckingAccount) {
				((CheckingAccount)account).deductFee();
			}
		}
	}
	
	public void printAllAccounts() {
		for(Account account : accounts) {
			account.print();
		}
	}
}
