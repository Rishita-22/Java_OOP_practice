class Student
{
    private String name;
    private int rollNo;
    private double marks;

    Student(String n, int r, double marks)
    {
        name = n;
        rollNo = r;
        this.marks = marks;
    }

    void disp()
    {
        System.out.println("My Name = " + name);
        System.out.println("My RollNo = " + rollNo);
        System.out.println("My Marks = " + marks);
    }
}

class Oop
{
    public static void main(String arg[])
    {
        Student s = new Student("Muna", 1, 90.50);
        s.disp();

        Student s1 = new Student("Kuna", 2, 80.50);
        s1.disp();
    }
}
