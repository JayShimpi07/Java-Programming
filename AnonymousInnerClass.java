interface A
{
	void display();
	void info();
}
class AnonymousInnerClass
{
	public static void main (String [] args)
	{
		A a = new A()
				{
					public void display()
					{
						System.out.println("Display Method ()");
					}
					public void info()
					{
						System.out.println("Info Method ()");
					}
				};
		a.display();
		a.info();
	}
}