class Test
{
	void m1()
	{
		m2(); // this is indirevtly called here to call m2() //indirectly it is this.m2()
		      // has to be written in first line inside constructor , anywhere else will lead to error
		System.out.println("m1 mathod");
	}

	void m2()
	{
		System.out.println("m2 method");
	}

	public static void main(String[]args)
	{
		Test t=new Test();
		t.m1();
	}
}

/*

o/p-


C:\Users\hp\Desktop\java oops\'this' usage>javac this_usage2.java

C:\Users\hp\Desktop\java oops\'this' usage>java Test
m2 method
m1 mathod

*/