class Test
{
	int a = 1000;
	int b = 2000;

	static int c = 3000;
	static int d = 4000;

	void m1(int a, char ch)
	{
		System.out.println(a);
		System.out.println(ch);
	}

	void m2(int a, int b, int c)
	{
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}

	static void m3(String str)
	{
		System.out.println(str);
	}

	static void m4(String str1, String str2)
	{
		System.out.println(str1);
		System.out.println(str2);
	}

	Test(char ch, boolean b)
	{
		System.out.println(ch);
		System.out.println(b);
	}

	Test(int a)
	{
		System.out.println(a);
	}

	Test()
	{}

	public static void main(String[] args)
	{
		Test t1 = new Test('s',true);
		Test t2 = new Test(10);
	}

}