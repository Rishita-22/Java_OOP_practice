class Base
{
	static int i=10;
	static 
	{
		
		System.out.println("first static block" +i);
	}
	
	

	public static void main(String[] args)
	{
		//methodOne();
		System.out.println("main method");
	}
     static int j=20;
	public static void methodOne()
	{
		System.out.println("hi"+i+" "+j);
	}

	static 
	{

		System.out.println("second static block "+j);
	}

	
	
}