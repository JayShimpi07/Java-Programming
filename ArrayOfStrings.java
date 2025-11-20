import java.util.*;
class ArrayOfStrings
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		int i;
		String [] s = new String [5];
		System.out.println("Enter "+s.length+" Strings ");
		for (i=0;i<s.length;i++)
			s[i]=in.nextLine();
		System.out.println("Strings Are ....");
		for(String t : s)
			System.out.println(t);
	}
}