import java.util.*;
class PalindromeNumber
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		int n,rev=0,r,temp;
		System.out.println("Enter the Number");
		n=in.nextInt();
		temp=n;
		while(n!=0)
		{
			r=n%10;
			rev=rev*10+r;
			n=n/10;
	}
	if(temp==rev)
	System.out.println(temp +" is Palindrome Number");
	else
	System.out.println(temp +" is not a Palindrome Number");
}
}
