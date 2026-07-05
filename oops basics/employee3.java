class Employee
{
	private String name;
	private String id;
	private int exp;
	private int sal;
	private double hi;
	void set(String n,String i,int e,int s,double h)
	{
		name=n;
		id=i;
		exp=e;
		sal=s;
		hi=h;
	}
	void disp()
	{
		System.out.println("Employee name:"+name);
		System.out.println("Employee Id:"+id);
		System.out.println("Employee experience:"+exp);
		System.out.println("Employee salary:"+sal);
		System.out.println("Employee height:"+hi);
		System.out.println("_____________");
	}
}
class Test
{
	public static void main(String arg[])
	{
		Employee e=new Employee();
		e.set("Muna","E201",5,60000,5.3);
		e.disp();
		Employee e1=new Employee();
		e1.set("Kuna","F451",4,30000,5.1);
		e1.disp();
	}
}