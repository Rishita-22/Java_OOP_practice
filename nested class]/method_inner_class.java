 class A
{
	 
         void show()
         {
         	   int x=10;
               class B  // can be accessed inside method only 
               {
                    int y=20;
                    void disp()
                    {
                        System.out.println(x+" "+y);
                     }
               }
               class C  // can be accessed inside method only 
               {
                int z=30;
               	 void look()
                 {
                    System.out.println(x+" "+z);
                 }
               }
               B obj=new B();
               obj.disp();
               C ob1=new C();
               ob1.look();
         }
	

}
class Test
{
	public static void main(String arg[])
	{
        A ob=new A();
        ob.show();
	}
}

/*

o/p-
C:\Users\hp\Desktop\java oops\nested class]>java Test
10 20
10 30

*/