class MyThread extends Thread
{
	public void run()
	{
		for(int i=1;i<=30;i++)
		System.out.println("From MyThread: i = "+i);
	}
}
class AnotherThread extends Thread
{
	public void run()
	{
		for(int j=30;j>=1;j--)
		System.out.println("Another Thread: j = "+j);
	}
}
class ThreadTest
{
	public static void main (String [] args)
	{
		MyThread t1 = new MyThread();
		AnotherThread t2 = new AnotherThread();
		t1.start();
		t2.start();
	}
}