class A extends Thread
{
	public void run()
	{
		for (int i=1;i<=30;i++)
		System.out.println("i = "+i);
		System.out.println(Thread.currentThread());
	}
}
class B extends Thread
{
	public void run()
	{
		for (int j =1;j<=30;j++)
		System.out.println("j = "+j);
		System.out.println(Thread.currentThread());
	}
}
class Test
{
	public static void main (String [] args)
	{
		A a = new A();
		B b = new B();

		a.start();
		b.start();

		for(int k=1;k<=50;k++)
		System.out.println("k = "+k);

		Thread mainThread = Thread.currentThread();
		System.out.println(mainThread);


	}
}