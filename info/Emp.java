package info;
public class Emp
{
private int emp_no;
private String name;
private double salary;
public Emp (int a, String b, double c)
{
emp_no = a;
name = b;
salary = c;
}
public void show()
{
System.out.println("Emp No:" + emp_no + ",Name :"
+name+",Salary : " +salary);
}
}