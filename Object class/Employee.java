class Employee
{
	int emp_no;
	String name;
	double salary;

	Employee(int a, String b, double c)
	{
		emp_no=a;
		name=b;
		salary=c;
	}
	public String toString()
	{
		String str = (emp_no+"\t"+name+"\t"+salary);
		return (str);
	}
	public static void main (String [] args)
	{
		Employee e1 = new Employee (10,"Ajay",50000.0);
		Employee e2 = new Employee (20,"Jay",60000.0);
		System.out.println(e1);
		System.out.println(e2);
	}
}
