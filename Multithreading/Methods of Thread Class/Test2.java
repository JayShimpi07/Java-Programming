class A extends Thread
{
	public void run()
	{
		for(int i=1;i<=10;i++)
		System.out.println(i +"\tJay Shimpi");
		try
		{
			Thread.sleep(1000);
		}
		catch(InterruptedException e)
		{
			System.out.println(e);
		}
	}
}
class Test2
{
	public static void main (String [] args)
	{
		A a = new A ();
		a.start();
		System.out.println("Thread Alive : "+a.isAlive());

		try
		{
			Thread.sleep(11000);
		}
		catch(InterruptedException e)
		{
			System.out.println(e);
		}
		System.out.println("Thread Alive : "+a.isAlive());
	}
}