class Test
{
	int a=10;
	int b=20;

	void add(int a, int b) // args name same as instance variable name so this has to be used to refer to instamce variable
	{
		System.out.println(a+b);
		System.out.println(this.a+this.b);
	}
	public static void main(String[]args)
	{
		Test t=new Test();
		t.add(100,200);
	}
}

/* 

o/p-

C:\Users\hp\Desktop\java oops\'this' usage>javac this_usage1.java

C:\Users\hp\Desktop\java oops\'this' usage>java Test
300
30

*/