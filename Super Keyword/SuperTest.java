//Use of super method()
class Person
{
	int age;
	String name;
	Person(int a, String s)
	{
		age=a;
		name=s;
	}
}
class Employee extends Person
{
	double salary;
	Employee(int a, String s, double sal)
	{
		super(a,s);
		salary=sal;
	}
	void display()
	{
		System.out.println("Emp_Age = "+age);
		System.out.println("Emp_Name = "+name);
		System.out.println("Emp_Salary = "+salary);
	}
}
class SuperTest
{
	public static void main (String [] args)
	{
		Employee e = new Employee(17,"Jay",100000);
		e.display();
	}
}