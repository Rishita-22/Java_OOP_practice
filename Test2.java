class Base
{
	static int i=getI();
	static 
	{
		methodOne();
		
		System.out.println("first static block" +i+" "+j);
	}
		
     
    static int getI()
     {
           System.out.println("I craete "+i);
           return 10;
     }
     public static void methodOne()
	{
		System.out.println("hi"+i+" "+j);
	}
	static int j=getJ();
	static int getJ()
	{
		  System.out.println("J craete "+j);
           return 20;
	}

	static 
	{

		System.out.println("second static block "+j);
	}

	
	
}

class Test2
{
       public static void main(String[] args)
	{
		Base.methodOne();
		Base.methodOne();
		
		System.out.println("main method" );
	}

}