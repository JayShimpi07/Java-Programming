class A extends Thread
{
	A(String name)
	{
		super(name);
	}
	public void run()
	{
		for (int i=1;i<=10;i++)
		{
			System.out.println("From Thread "+getName()+ " i = "+i);
		}
	}
}
class Test3
{
	public static void main (String [] args)
	{
		A t1 = new A ("First");
		A t2 = new A ("Second");
		A t3 = new A ("Third");

		t1.start();
		t2.start();
		t3.start();

		try
		{
			t1.join();
			t2.join();
			t3.join();
		}
		catch(InterruptedException e)
		{
			System.out.println(e);
		}
		for (int i=1;i<=10;i++)
		System.out.println("From Thread Main i = "+i);
	}
}


