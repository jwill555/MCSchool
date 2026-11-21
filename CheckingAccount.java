
public class CheckingAccount extends BankAccount{
	
	static final double FEE = 0.15;
	
	CheckingAccount(String name, double intial)
	{
		super(name,intial);
		this.setAccountNumber(this.getAccountNumber().concat("-10"));
	}
	
	@Override
	public boolean withdraw(double amount)
	{
		if (getBalance() >= amount)
		{
			this.setBalance(this.getBalance() - amount - FEE);
			return true;
		}
		return false;
	}
}
