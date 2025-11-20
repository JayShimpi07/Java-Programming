import java.util.*;
class InvalidAgeException extends Exception
{
	InvalidAgeException(String msg)
	{
		super(msg);
	}
}
class CustomException1
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		int age;
		try
		{
			System.out.println("Enter your Age");
			age=in.nextInt();
			if(age<0)
			throw new InvalidAgeException("Age Can't be Negative ");
			if(age>130)
			throw new InvalidAgeException("Age is tooo Large");

			System.out.println("Next Year You Will Be "+(age+1));
		}
		catch(InputMismatchException e)
		{
			System.out.println("Invaid Input");
		}
		catch(InvalidAgeException e1)
		{
			System.out.println(e1);
		}
		System.out.println("Thank You!");

	}
}