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
class Student extends Person
{
	int rollno;
	double mark;
	Student()
	{

	}
	Student(String name,int age,int rollno,double mark)
	{
		super(name,age);
		this.rollno=rollno;
		this.mark=mark;
	}
	void look()
	{
		System.out.println("Rollnumber="+rollno);
		System.out.println("Mark="+mark);
	}
	void update(int rollno,double mark)
	{
		this.rollno=rollno;
		this.mark=mark;
	}
	void setRollno(int rollno)
	{
		this.rollno=rollno;
	}
	void setMark(double mark)
	{
		this.mark=mark;
	}
	int getRollno()
	{
		return this.rollno;
	}
	double getMark()
	{
		return this.mark;
	}
}
class Test
{
	public static void main(String arg[])
	{
		Student ob=new Student();
		Student obj=new Student("Kuna",19,2,88.32);
		ob.disp();
		ob.look();
		obj.disp();
		obj.look();
		obj.setAge(20);
		System.out.println("Updated age="+obj.getAge());
		obj.setMark(90.54);
		System.out.println("Updated mark="+obj.getMark());
	}

}