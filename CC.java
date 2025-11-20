//HIERARCHICAL INTERITANCE
class AA
{
	int x;
	void setX(int a)
	{
		x=a;
	}
}
class BB extends AA
{
	int y;
	void setY(int a)
	{
		y=a;
	}
	void display()
	{
		System.out.println("y ="+y);
	}
}
class CC extends AA
{
	int z;
	void setZ(int a)
	{
		z=a;
	}
	void display()
	{
		System.out.println("x ="+x);
		System.out.println("z ="+z);
	}
	public static void main (String [] args)
	{
		CC c = new CC ();
		c.setX(10);
		c.setZ(30);
		c.display();
	}
}