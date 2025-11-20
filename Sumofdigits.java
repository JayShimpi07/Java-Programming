import java.util.*;
class Sumofdigits
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

		int sum=0,n,r;

		System.out.println("Enter the number");
		n=in.nextInt();
		while(n!=0)
		{
			r=n%10;
			sum=sum+r;
			n=n/10;
	}
	System.out.println("Sum of Digits = "+sum);
}
}
