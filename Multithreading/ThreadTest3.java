//Thread(String name)
class ThreadTest3
{
	public static void main (String [] args)
	{
		Thread t1 = new Thread("First");
		Thread t2 = new Thread("Second");
		System.out.println(t1);
		System.out.println(t2);
	}
}