import java.util.Scanner;
class Employee
{
	private String nm;
	private String id;
	private int exp;
	private int sal;
	private double h;
	void set()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name:");
		nm=sc.nextLine();
		System.out.println("Enter id:");
		id=sc.nextLine();
		System.out.println("Enter experience:");
		exp=sc.nextInt();
		System.out.println("Enter salary:");
		sal=sc.nextInt();
		System.out.println("Enter height:");
		h=sc.nextDouble();
	}
	void disp()
	{
		System.out.println("Employee name:"+nm);
		System.out.println("Employee Id:"+id);
		System.out.println("Employee experience:"+exp);
		System.out.println("Employee salary:"+sal);
		System.out.println("Employee height:"+h);
	}
}
class Test
{
	public static void main(String arg[])
	{
		Employee e=new Employee();
		e.set();
		e.disp();
		Employee e1=new Employee();
		e1.set();
		e1.disp();
	}
}