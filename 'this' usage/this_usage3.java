class Test
{
	Test()
	{
		this(10);
		System.out.println("0 arg constructor");
	}

	Test(int a)
	{
		this(10,20);
		System.out.println(a);
	}

	Test(int a, int b)
	{
		System.out.println(a+"-------"+b);
	}

	public static void main(String[] args)
	{
		Test t=new Test();
	}
}

/*

o/p-


C:\Users\hp\Desktop\java oops\'this' usage>javac this_usage3.java

C:\Users\hp\Desktop\java oops\'this' usage>java Test
10-------20
10
0 arg constructor

*/