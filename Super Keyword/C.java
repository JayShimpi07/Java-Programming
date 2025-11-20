//Use of Super Method() (Calling Parameterized Constructor of Superclass)
class A
{
	int x;
	A(int a)
	{
		x=a;
	}
}
class B extends A
{
	int y;
	B(int a, int b)
	{
		super(a);
		y=b;
	}
}
class C extends B
{
	int z;
	C(int a, int b, int c)
	{
		super(a,b);
		z=c;
	}
	void display()
	{
		System.out.println("x = "+x);
		System.out.println("y = "+y);
		System.out.println("z = "+z);
	}
	public static void main (String [] args)
	{
		C c = new C(10,20,30);
		c.display();
	}
}