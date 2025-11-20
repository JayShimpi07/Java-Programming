class Table
{
	void printTable(int n)
	{
		System.out.println("Multiplication Table of "+n+" is as fallows");
		for (int i=1;i<=10;i++)
		{
			System.out.println(n + "X" +i+ "="+(n*i));
			try
			{
				Thread.sleep(500);
			}
			catch(Exception e)
			{
				System.out.println(e);
			}
		}
		System.out.println("---------------------------------------------");
	}
}
class FirstThread extends Thread
{
	Table table;
	FirstThread(Table t)
	{
		table=t;
	}
	public void run()
	{
		synchronized(table)
		{
			table.printTable(5);
		}
	}
}
class SecondThread extends Thread
{
	Table table;
	SecondThread(Table t)
	{
		table=t;
	}
	public void run()
	{
		synchronized(table)
		{
			table.printTable(7);
		}
	}
}
class SysnTest2
{
	public static void main (String [] args)
	{
		Table table = new Table();

		FirstThread t1 = new FirstThread(table);
		t1.start();
		SecondThread t2 = new SecondThread(table);
		t2.start();
	}
}