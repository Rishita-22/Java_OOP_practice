class Base
{
	static int i=getI();
	static 
	{
		methodOne();
		System.out.println("first static block" +i);
	}
	
	
	public static void main(String[] args)
	{
		//methodOne();
		System.out.println("main method");
	}

    static int j=getJ();

    static int getI()
     {
           System.out.println("I create "+i);
           return 10;
     }

	public static void methodOne()
	{
		System.out.println("hi"+i+" "+j);
	}

	static int getJ()
	{
		  System.out.println("J create "+j);
           return 20;
	}

	static 
	{

		System.out.println("second static block "+j);
	}

	
	
}