//Thread()

class ThreadTest1
{
	public static void main (String [] args)
	{
		Thread t1 = new Thread ();
		Thread t2 = new Thread ();
		Thread t3 = new Thread ();


		System.out.println(t1);
		System.out.println(t2);
		System.out.println(t3);

		t1.start();
	}
}