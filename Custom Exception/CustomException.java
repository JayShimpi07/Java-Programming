class MyException extends Exception
{
	MyException(String msg)
	{
		super(msg);
	}
}
class CustomException
{
	public static void main (String [] args)
	{
		int age = 20;
		try
		{
			if(age<18)
				throw new MyException("Teenager");
			else
				System.out.println("Valid Age");
		}
		catch(MyException e)
		{
			System.out.println(e);
		}
		System.out.println("Thank You!");
	}
}
