class Square
{
	int s;
	Square()
	{

	}
	Square(int x)
	{
		s=x;
	}
	void show()
	{
		System.out.println("side of Square:"+s);
	}
	int area()
	{
		return s*s;
	}
	int perimeter()
	{
		return 4*s;
	}
}
class Test
{
	public static void main(String arg[])
	{
		Square s1=new Square();
		s1.show();
		System.out.println("Area of square="+s1.area());
		System.out.println("perimeter of square="+s1.perimeter());
		Square s2=new Square(4);
		s2.show();
		System.out.println("Area of square="+s2.area());
		System.out.println("perimeter of square="+s2.perimeter());
	}
}