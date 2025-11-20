class A
{
	int x;
	void setX(int a)
	{
		x=a;
	}
}
class B extends A
{
	int y;
	void setY(int a)
	{
		y=a;
	}
}
class C extends A
{
	int z;
	void setZ(int a)
	{
		z=a;
	}
	void display()
	{
		System.out.println("x = "+x);
		System.out.println("y = "+y);
		System.out.println("z = "+z);
	}
class HR
{
	B b = new B();
	C c = new c();
	c.display()

	}
}