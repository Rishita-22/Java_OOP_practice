// 'this' keyword provides dynamic input to instance variable directly

import java.util.*;
class Student
{
	String sname;
	int sno;

	Student()
	{
		Scanner s=new Scanner(System.in);

		System.out.println("Enter Name: ");
	    sname=s.next(); // indirectly/implicitly instance variable sname is refered , as this.sname applied by compiler 
		 
		System.out.println("Enter no: ");
		sno=s.nextInt();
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