class BankAccount
{
	private String accountHolderName;
	private int accountNumber;
	private double balance;
	BankAccount(String accountHolderName,int accountNumber,double balance)
	{
		this.accountHolderName=accountHolderName;
		this.accountNumber=accountNumber;
		this.balance=balance;
	}
	void display()
	{
		System.out.println("Account Holder: "+accountHolderName);
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance: "+balance);
	}
	void update(String name,int number,double balance)
	{
		this.accountHolderName=name;
		this.accountNumber=number;
		this.balance=balance;
	}
	void setAccountHolderName(String name)
	{
		this.accountHolderName=name;
	}
	void setAccountNumber(int number)
	{
		this.accountNumber=number;
	}
	void setBalance(double balance)
	{
		this.balance=balance;
	}
	String getAccountHolderName()
	{
		return this.accountHolderName;
	}
	int getAccountNumber()
	{
		return this.accountNumber;
	}
	double getBalance()
	{
		return this.balance;
	}
	void deposit(double amount)
	{
		if(amount>0)
		{
			this.balance+=amount;
			System.out.println(amount+" deposited.");
		}
		else 
		{
			System.out.println("Invalid deposite amount.");
		}
	}
	void withdraw(double amount)
	{
		if(amount>0 && amount<=balance)
		{
			this.balance-=amount;
			System.out.println(amount+" withdrawn.");
		}
		else {
			System.out.println("Insufficient balance or Invalid amount.");
		}
	}
}
class Test
{
	public static void main(String arg[])
	{
		BankAccount b1=new BankAccount("Amit",1001,5000.00);
		b1.display();
		b1.deposit(2000);
		b1.display();
		b1.withdraw(1500);
		b1.display();
		b1.setAccountHolderName("Amit Kumar");
		System.out.println("Updated Name:"+b1.getAccountHolderName());
	}
}