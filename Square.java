import java.util.*;
class Square
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

		System.out.println("Enter the Number");

		int n = in.nextInt();
		int s = n*n;

		System.out.println("Square of "+n+" = "+s);
	}
}