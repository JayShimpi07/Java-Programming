//Thread(Runnable target)
//Thread(Runnable target, String Name)
class PrintName implements Runnable
{
	public void run()
	{
		for(int i=1; i<=10; i++)
		System.out.println("Jay Shimpi");
	}
}
class ThreadTest2
{
	public static void main (String [] args)
	{
		Thread t1 = new Thread(new PrintName(),"First");
		Thread t2 = new Thread(new PrintName(),"Second");
		System.out.println(t1);
		System.out.println(t2);
		t1.start();
		t2.start();

	}
}