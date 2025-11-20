//Creating a thread by implementing Runnable Interface

class A implements Runnable
{
	public void run()
	{
		for(int i =1;i<=30;i++)
		System.out.println("Thread A: i = "+i);
		System.out.println("Exiting Thread A");
	}
}
class B implements Runnable
{
	public void run()
	{
		for(int j =1;j<=30;j++)
		System.out.println("Thread B: j = "+j);
		System.out.println("Exiting Thread B");
	}
}
class C implements Runnable
{
	public void run()
	{
		for(int k =1;k<=30;k++)
		System.out.println("Thread C: k = "+k);
		System.out.println("Exiting Thread C");
	}
}
class Test1
{
	public static void main (String [] args)
	{
		Thread t1 = new Thread (new A());
		Thread t2 = new Thread (new B());
		Thread t3 = new Thread (new C());
		t1.start();
		t2.start();
		t3.start();
	}
}
