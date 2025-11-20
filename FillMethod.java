import java.util.*;
class FillMethod
{
	public static void main (String [] args)
	{
		int [] a = new int [10];

		Arrays.fill(a,50);

		for(int v : a)
		System.out.println(v);
}
}