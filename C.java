//MUTLI-LEVEL INHERITANCE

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
class C extends B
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
	public static void main (String [] args)
	{
		C c = new C();
		c.setX(10);
		c.setY(20);
		c.setZ(30);
		c.display();
	}
}