package lab2;

public class BankTest {
	public static void main(String[] args) {
		Bank bank = new Bank();
		
		SavingsAccount sa1 = new SavingsAccount(1001,1000,5);
		SavingsAccount sa2 = new SavingsAccount(1002,2000,10);
		
		CheckingAccount ca1 = new CheckingAccount(2001,500);
		CheckingAccount ca2 = new CheckingAccount(2002,800);
		
		bank.openAccount(sa1);
		bank.openAccount(sa2);
		bank.openAccount(ca1);
		bank.openAccount(ca2);
		
		ca1.deposit(100);
		ca1.withdraw(50);
		ca1.deposit(30);
		ca1.withdraw(20);
		
		System.out.println("Before update: ");
		bank.printAllAccounts();
		
		bank.update();
		
		System.out.println("\nAfter update: ");
		bank.printAllAccounts();
		
		sa1.transfer(200, ca2);
		
		System.out.println("\nAfter transfer: ");
		bank.printAllAccounts();
		
		bank.closeAccount(1002);
		
		System.out.println("\nAfter closing account 1002: ");
		bank.printAllAccounts();
		
	}
}
