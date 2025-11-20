import java.util.*;
class BS
{
	public static void main (String [] args)
	{
		int [] a = {10,20,30,40,50,60,70,80,90,100};

		int i = Arrays.binarySearch(a,60);

		System.out.println("i="+i);
}
}