class A
{
	void display()
	{
		System.out.println("From A class display");
	}
}
class B extends A
{
	void display()
	{
		System.out.println("From B class display");
	}
	public static void main (String [] args)
	{
		B b = new B();
		b.display();
	}
}