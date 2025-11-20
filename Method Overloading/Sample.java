//METHOD OVERLOADING
class Sample
{
	void max (int a, int b)
	{
		if(a>b)
		System.out.println("Max = "+a);
		else
		System.out.println("Max = "+b);
	}
	void max (int a, int b, int c)
	{
		if(a>b&&a>c)
		System.out.println("Max = "+a);
		else if (b>a&&b>c)
		System.out.println("Max = "+b);
		else
		System.out.println("Max = "+c);
	}
	void max (double a, double b)
	{
		if(a>b)
		System.out.println("Max = "+a);
		else
		System.out.println("Max = "+b);
	}
	public static void main (String [] args)
	{
		Sample s = new Sample ();
		s.max(10,20);
		s.max(3.122,5.678);
		s.max(142,78,943);
	}
}