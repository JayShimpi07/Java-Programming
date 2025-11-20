class Test
{
	public static void main (String [] args)
	{
		int a=10 , b=5 , c=5;
		try
		{
			int x = a/(b-c);
			System.out.println("x = "+x);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Caught an Exception");
			System.out.println("Divide by Zero");
		}
		int y = a/(b+c);
		System.out.println("y = "+y);
	}
}
