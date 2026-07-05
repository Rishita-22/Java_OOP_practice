class Employee
{
    private String name;
    private int id;
    private int age;
    private double salary;
    private String department;

    Employee(String n, int i, int a, double s, String d)
    {
        name = n;
        id = i;
        age = a;
        salary = s;
        department = d;
    }

    void disp()
    {
        System.out.println("Employee Name = " + name);
        System.out.println("Employee ID = " + id);
        System.out.println("Employee Age = " + age);
        System.out.println("Employee Salary = " + salary);
        System.out.println("Employee Department = " + department);
    }
}

class Oop
{
    public static void main(String arg[])
    {
        Employee e1 = new Employee("Ravi", 101, 25, 35000.50, "IT");
        e1.disp();

        Employee e2 = new Employee("Anita", 102, 28, 42000.00, "HR");
        e2.disp();
    }
}
