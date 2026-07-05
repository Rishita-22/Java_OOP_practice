class A
{
	 
 static  class B
	{
        
        static void show()
         {
         	System.out.println("show method ");
         }
	}

}
class Test
{
	public static void main(String arg[])
	{
      A.B.show(); // static method inside another static method can be accessed directly
                  // as class B is static we can directly access B using A.B
                  // if we need to access varibles inside A class then we need to make ob of A

	}
}

/*

o/p-
C:\Users\hp\Desktop\java oops\nested class]>java Test
show method

*/