import java.util.*;
class StringBufferTime
{
	public static void main (String [] args)
	{
		StringBuffer s = new StringBuffer();

		Date start = new Date ();

		for(int i=1;i<=100000;i++)
			s = s.append("a");

		Date end = new Date();

		System.out.println("Processing Time = "+ (end.getTime()-start.getTime())+" ms");
}
}