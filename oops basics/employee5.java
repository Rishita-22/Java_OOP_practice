class Employee
{
	String nm;
	String id;
	String h;
	int exp;
	int sal;
}
class Test
{
	public static void main(String arg[])
	{
		Employee e=new Employee();
		e.nm="Bob";
		e.id="E201";
		e.h="Coding";
		e.exp=4;
		e.sal=50000;
		System.out.println("Employee name="+e.nm);
		System.out.println("Employee Id="+e.id);
		System.out.println("Employee hobby="+e.h);
		System.out.println("Employee experience="+e.exp);
		System.out.println("Employee salary="+e.sal);
		System.out.println("______________");
		Employee e1=new Employee();
		e1.nm="Raju";
		e1.id="E342";
		e1.h="Gaming";
		e1.exp=6;
		e1.sal=70000;
		System.out.println("Employee name="+e1.nm);
		System.out.println("Employee Id="+e1.id);
		System.out.println("Employee hobbey="+e1.h);
		System.out.println("Employee experience="+e1.exp);
		System.out.println("Employee salary="+e1.sal);
	}
}