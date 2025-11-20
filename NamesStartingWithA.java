import java.util.*;
class NamesStartingWithA
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		int i;
		String [] s = new String [5];
		System.out.println("Enter "+s.length+" Strings ");
		for(i=0;i<s.length;i++)
			s[i]=in.nextLine();

		System.out.println("Names Starting With 'A' or 'a' are as fallows..");
		for(String t: s)
			if(t.charAt(0)=='A' || t.charAt(0)=='a')
				System.out.println(t);
}
}