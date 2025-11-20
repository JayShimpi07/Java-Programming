class MyTime
{
	int hours;
	int minutes;
	int seconds;

	MyTime()									//Default Constructor
	{
		hours=0;
		minutes=0;
		seconds=0;
	}
	MyTime(int h,int m,int s)					//Parameterized Constructor
	{
		hours=h;
		minutes=m;
		seconds=s;
	}
	void display()
	{
		System.out.println("Time is: "+hours+":"+minutes+":"+seconds);
	}
	public static void main (String [] args)
	{
		MyTime t1 = new MyTime();
		MyTime t2 = new MyTime(10,30,15);
		t1.display();
		t2.display();
	}
}