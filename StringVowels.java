import java.util.*;
class StringVowels
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

		int c=0,x;

		System.out.println("Enter the String");
		String str = in.nextLine();

		for(x=0;x<str.length();x++)
		{
			char ch = str.charAt(x);

			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u');
			{
				c++;
		}
	    }
	System.out.println("Number of Vowels ="+c);
}
}