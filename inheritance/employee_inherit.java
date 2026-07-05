class Person
{
	String name;
	int age;
	Person()
	{

	}
	Person(String name,int age)
	{
        this.name=name;
        this.age=age;
	}
	void disp()
	{
		System.out.println("Name="+name);
		System.out.println("Age="+age);
	}
	void update(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	void setName(String name)
	{
		this.name=name;
	}
	void setAge(int age)
	{
		this.age=age;
	}
	String getName()
	{
		return this.name;
	}
	int getAge()
	{
		return this.age;
	}
}
class Employee extends Person
{
	String id;
	int salary;
	int contactno;
	Employee()
	{

	}
	Employee(String name,int age,String id,int salary,int contactno)
	{
		super(name,age);
		this.id=id;
		this.salary=salary;
		this.contactno=contactno;
	}
	void look()
	{
		System.out.println("Id="+id);
		System.out.println("Salary="+salary);
		System.out.println("Contact Number="+contactno);
	}
	void update(String id,int salary,int contactno)
	{
		this.id=id;
        this.salary=salary;
		this.contactno=contactno;
	}
	void setId(String id)
	{
		this.id=id;
	}
	String getId()
	{
		return this.id;
	}
	void setSalary(int salary)
	{
		this.salary=salary;
	}
	int getSalary()
	{
		return this.salary;
	}
	void setContactno(int contactno)
	{
		this.contactno=contactno;
	}
	int getContactno()
	{
		return this.contactno;
	}
}
class Test
{
	public static void main(String arg[])
	{
		Employee ob=new Employee();
		Employee obj=new Employee("Bob",25,"E201",50000,256984);
		ob.disp();
		ob.look();
		obj.disp();
		obj.look();
		obj.setId("G605");
		System.out.println("Updated id="+obj.getId());
		obj.setContactno(369587);
		System.out.println("Updated contactNo="+obj.getContactno());
	}
}