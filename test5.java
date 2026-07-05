class Base
{
	static int i=10;
	int a=30;
	Base()
	{
		System.out.println("base constructor ");
	}
	static int j=20;
	int b=getB();
	static
	{
		methodx();
		System.out.println("base static block"+j );
	}
	{
		methodOne();
		System.out.println("base non static block" +b);
	}
	public  void methodOne()
	{
		System.out.println(j+" " +b);
	}
	public static void methodx()
		{
			System.out.println("hi");
		}
	 int getB()
	{
		  System.out.println("B craete "+a+" "+b);
           return 40;
	}
	
    
}

//derive class

class Derived extends Base 
{
	static int x=100;
	int c=40;
    Derived()
	{
		System.out.println("derive constructor ");
	}
	static 
	{
		
		System.out.println("derived first static block");
	}

	{
        methodTwo();
		System.out.println("derive non static block" );
	}

	public  void methodTwo()
	{
		System.out.println("hi"+d);
	}

	static 
	{
		System.out.println("derived second static block");
	}
	static int y=200;
	int d=50;
}



class Test
{
	public static void main(String[] args)
	{
		
		Derived ob=new Derived();
		System.out.println(ob.d);
	}
}
