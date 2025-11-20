//Use of Super Keyword
class A
{
	int i;
}
class B extends A
{
	int i;
	B(int a , int b)
	{
		super.i=a;
		i=b;
	}
	void display()
	{
		System.out.println("i from Superclass = "+super.i);
		System.out.println("i from Subclass = "+i);
	}
	public static void main (String [] args)
	{
		B b = new B(10,20);
		b.display();
	}
}