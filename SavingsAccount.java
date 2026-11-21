
public class SavingsAccount extends BankAccount {
	
	private double rate = .25;
	private int savingsNumber = 0;
	private String accountNumber;
	
	SavingsAccount(String name, double balance)
	{
		super(name,balance);
		this.accountNumber = "100002" + "-" + savingsNumber++;
	}
	SavingsAccount(SavingsAccount sA, double intial)
	{
		super(sA, intial);
		this.rate = sA.rate;
		this.savingsNumber = sA.savingsNumber;
		this.accountNumber = sA.accountNumber.substring(0,sA.accountNumber.length() -1) + savingsNumber++;
		
	}
	
	public void postInterest()
	{
		setBalance(this.getBalance() + (this.getBalance() * (rate / 10) / 12 ));
	}
	
	@Override
	public String getAccountNumber()
	{
		return this.accountNumber;
	}
	
}
