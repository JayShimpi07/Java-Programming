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
}
class C extends A
{
	void display()
	{
		System.out.println("From C class display");
	}
}
class DMDTest
{
	public static void main (String [] args)
	{
		A 	ref;

		ref = new A();
		ref.display();

		ref = new B();
		ref.display();

		ref = new C();
		ref.display();
	}
}
