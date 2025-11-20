import java.util.*;
class SortMethod
{
	public static void main (String [] args)
	{
		int [] a = {89,66,98,4,77,10,51,6,23,19};
		System.out.println("Before Sorting");
		for(int v : a)
		System.out.println(v);
		Arrays.sort(a);
		System.out.println("After Sorting");
		for(int v : a)
		System.out.println(v);
	}
}