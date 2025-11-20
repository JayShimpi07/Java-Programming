//SINGLE INHERITANCE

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
	void display()
	{
		System.out.println("x= "+x);
		System.out.println("y= "+y);
	}
	public static void main (String [] args)
	{
		B b = new B();
		b.setX(10);
		b.setY(20);
		b.display();
	}
}