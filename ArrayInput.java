import java.util.*;
class ArrayInput
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		int [] a = new int [5];
		int i;
		System.out.println("Enter " +a.length+" Numbers ");
		for(i=0;i<a.length;i++)
			a[i]=in.nextInt();

		System.out.println("Array Elements are:");
		for(int x : a )
			System.out.println(x);
}
}