import java.util.*;
class Test2
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

        try
        {
			System.out.println("Enter your age ");
			int age = in.nextInt();
			System.out.println("Next year you will be "+(age+1));
		}
		catch(InputMismatchException e)
		{
			System.out.println("Invalid age");
		}
		System.out.println("Good Bye");

	}
}