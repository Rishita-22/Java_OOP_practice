class Employee
{
	private String name;
	private int exp;
	private String hobby;
	private double height;
	private int salary;
	Employee(String n,int e,String h,double he,int sal)
	{
		name=n;
		exp=e;
		hobby=h;
		height=he;
		salary=sal;
	}
	void disp()
	{
		System.out.println("Employee name="+name);
		System.out.println("Employee experience="+exp);
		System.out.println("Employee hobby="+hobby);
		System.out.println("Employee height="+height);
		System.out.println("Employee salary="+salary);
	}
}
class Test
{
	public static void main(String arg[])
	{
		Employee e=new Employee("Muna",5,"Gaming",5.3,50000);
		Employee e1=new Employee("Kuna",4,"Coding",5.1,80000);
		e.disp();
		e1.disp();
	}
}