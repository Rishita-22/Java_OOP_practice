class A
{
	 int x=10;
  class B
	{
         int y=20;
         void show()
         {
         	System.out.println(x+" "+y);
         }
	}

}
class Test
{
	public static void main(String arg[])
	{
      A ob=new A();
      A.B obj=ob.new B();
      obj.show();
      System.out.println(obj.y);
      //System.out.println(obj.x); error
      System.out.println(ob.x); 
	}
}

/* 

o/p-
C:\Users\hp\Desktop\java oops\nested class]>java Test
10 20
20
10

*/z