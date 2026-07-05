class Employee
{
	 private String n;  
	 private String h;
	 private double hi;
    private int sal;
    private String br;
    void set() 
    {
    	n="Muna";
    	h="Coding";
    	hi=5.1;
    	sal=50000;
    	br="CS";
    }
    void disp()
    {
    	System.out.println("Employee name:"+n);
    	System.out.println("Employee hobby:"+h);
    	System.out.println("Employee height:"+hi);
    	System.out.println("Employee salary:"+sal);
    	System.out.println("Employee branch:"+br);
    }
}
class Test
{
	public static void main(String arg[])
	{
		Employee e=new Employee();
	   e.set();
	   e.disp();  
	}
}