import java.util.*;
class Employee
{
	private int emp_no;
	private String name;
	private double salary;

	public void getData()
	{
		Scanner in = new Scanner (System.in);
		System.out.println("Enter Employee number");
		emp_no=in.nextInt();
		System.out.println("Enter Employee Name");
		name=in.next();
		System.out.println("Enter Employee Salary");
		salary=in.nextDouble();
	}
	public void putData()
	{
		System.out.println("Employee Number ="+emp_no);
		System.out.println("Employee Name ="+name);
		System.out.println("Employee Salary ="+salary);
		System.out.println("-----------------------------------");
	}
	public static void main (String [] args)
	{
		Employee e1 = new Employee();
		Employee e2 = new Employee();

		System.out.println("Enter First Employee Details ");
		e1.getData();
		System.out.println("Enter Second Employee Details ");
		e2.getData();

		System.out.println("First Employee Details: ");
		e1.putData();
		System.out.println("Second Employee Details: ");
		e2.putData();
	}
}
