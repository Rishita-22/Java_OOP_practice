// conversion of local variable to instance  variable by using 'this' keyword

import java.util.*;
class Student
{
	String sname;
	int sno;

	Student()
	{
		Scanner s=new Scanner(System.in);

		System.out.println("Enter Name: ");
		String sname=s.next(); // local variable sname created which stores name
		this.sname=sname; // local variable is converted to instance variable by using 'this' keyword as 'this' refers to instance variable 

		System.out.println("Enter no: ");
		int sno=s.nextInt();
		this.sno=sno;
	}

	void display()
	{
		System.out.println("--------Student details---------");
		System.out.println("Student name : " +sname);
		System.out.println("Student no : "+sno);
	}

	public static void main(String[] args)
	{
		Student s=new Student();
		s.display();
	}
}

/*

o/p-


C:\Users\hp\Desktop\java oops\'this' usage>java Student
Enter Name:
rishita
Enter no:
1234
--------Student details---------
Student name : rishita
Student no : 1234

*/