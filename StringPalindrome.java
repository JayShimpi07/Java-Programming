import java.util.*;
class StringPalindrome
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

		System.out.println("Enter the String");
		String str = in.nextLine();

		String rev = "";
		int i;
		for(i=str.length()-1;i>=0;i--)
		{
			char ch = str.charAt(i);
			rev=rev+ch;
	}
	if(str.equals(rev))
	System.out.println(str +" is a Palindrome String");
	else
	System.out.println(str +" is not a Palindrome String");
}
}