//Creating a Thread by Extending Thread Class

class A extends Thread
{
	public void run()
	{
		for(int i=1;i<=30;i++)
		System.out.println("Thread A: i = "+i);
		System.out.println("Exiting Thread A");
	}
}
class B extends Thread
{
	public void run()
	{
		for(int j=1;j<=30;j++)
		System.out.println("Thread B: j = "+j);
		System.out.println("Exiting Thread B");
	}
}
class C extends Thread
{
	public void run()
	{
		for(int k=1;k<=30;k++)
		System.out.println("Thread C: k = "+k);
		System.out.println("Exiting Thread C");
	}
}
class Test
{
	public static void main (String [] args)
	{
		A a = new A();
		B b = new B();
		C c = new C();
		a.start();
		b.start();
		c.start();
	}
}