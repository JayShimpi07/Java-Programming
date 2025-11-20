interface A
{
	void display();
}
interface B extends A
{
	void show();
}
class C implements B
{
	public void display()
	{
		System.out.println("From A interface display() ");
	}
	public void show()
	{
		System.out.println("From B interface show() ");
	}
}
class Sample
{
	public static void main (String [] args)
	{
		A a;
		B b;
		a = new C();
		a.display();
		b = new C();
		b.show();

	}
}