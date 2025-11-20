import java.util.*;
class Emp
{
	int emp_no;
	String name;
	double salary;

	void getData()
	{
		Scanner in = new Scanner (System.in);
		System.out.println("Enter Employee Number, Name and Salary");
		emp_no=in.nextInt();
		name=in.next();
		salary=in.nextDouble();
	}
	void putData()
	{
		System.out.println("\t"+emp_no+"\t\t"+name+"\t\t"+salary);
	}
	public static void main (String [] args)
	{
		Emp [] e = new Emp[5];
		System.out.println("Enter Information of 5 Employees");
		for(int i=0;i<e.length;i++)
		{
			e[i]=new Emp();
			e[i].getData();
		}
		System.out.println("Employee Information is as fallows");
		System.out.println("===========================================");
		System.out.println("\tEMP_NO\t\tNAME\t\tSALARY");
		System.out.println("===========================================");
		for(Emp obj : e)
		{
			obj.putData();
		}
		System.out.println("===========================================");
	}
}