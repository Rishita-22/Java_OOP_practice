class Base
{
	static int i=10;
	static
	{
	//	methodOne();
		System.out.println("base static block");
	}
	public static void methodOne()
	{
		System.out.println(j);
	}
	static int j=20;
}

class Derived extends Base 
{
	static int x=100;
	static 
	{
		methodTwo();
		System.out.println("derived first static block");
	}

	

	public static void methodTwo()
	{
		System.out.println(y);
	}

	static 
	{
		System.out.println("derived second static block");
	}
	static int y=200;
}
//derive class
class Test
{
	public static void main(String[] args)
	{
		
		System.out.println("main" +Derived.i);
	}
}
/*

o/p-

C:\Users\hp\Desktop\java oops>java Derived
0
base static block
0
derived first static block
derived second static block
200
derived main

*/