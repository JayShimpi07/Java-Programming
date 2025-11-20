import java.util.*;
class PN
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

		int n;

		System.out.println("Enter the Number");
		n=in.nextInt();

		if(n>0)
		System.out.println(+n +" is positive number");
		if(n<0)
		System.out.println(+n +" is negative number");
		if(n==0)
		System.out.println("Number Entered is Zero");
}
}