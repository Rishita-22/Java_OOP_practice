class Bank
{
	private String name;
	private int accNo;
	private double balance;

	Bank(String n, int a, double b)
	{
		name = n;
		accNo = a;
		balance = b;
	}

	void deposit(double amt)
	{
		balance = balance + amt;
		System.out.println("Deposited Amount= "+amt);

	}

	void withdraw(double amt)
	{
		if(amt <= balance)
		{
			balance = balance - amt;
			System.out.println("Withdraw Amount= "+amt);

		}
		else{
			System.out.println("Insufficient Balance");
		}
	}

	void disp()
	{
		System.out.println("Account name= "+name);
		System.out.println("Account No= "+accNo);
		System.out.println("Current Balance= "+balance);
	}
}

class Account
{
	public static void main(String args[])
	{
		Bank b = new Bank("Muna",1,1000);

		b.disp();
		b.deposit(2000);
		b.disp();
		b.withdraw(500);
		b.disp();
	}
}