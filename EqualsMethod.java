import java.util.*;
class EqualsMethod
{
	public static void main (String [] args)
	{
		int [] a1 = {10,20,30,40,50};
		int [] a2 = {10,20,30,50,40};

		if(Arrays.equals(a1,a2))
		System.out.println("Arrays are equal");
		else
		System.out.println("Arrays are not equal");
}
}