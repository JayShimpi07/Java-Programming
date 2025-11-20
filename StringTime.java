import java.util.*;
class StringTime
{
	public static void main (String [] args)
	{
		String s="";

		Date start = new Date ();

		for(int i=1;i<=100000;i++)
			s = s.concat("a");

		Date end = new Date();

		System.out.println("Processing Time = "+ (end.getTime()-start.getTime())+" ms");
}
}