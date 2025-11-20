import java.util.*;
class TableN
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

		int n,i;

		System.out.println("Enter the number");
		n=in.nextInt();
		System.out.println("Multiplication Table of "+n);

		for(i=1;i<=10;i++)
		{
			System.out.println(n*i);
	}
}
}
