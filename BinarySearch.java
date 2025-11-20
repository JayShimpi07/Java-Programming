import java.util.*;
class BinarySearch
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		int [] a = new int [5];
		int num,i;
		System.out.println("Enter "+a.length+ " Sorted Numbers");
		for(i=0;i<a.length;i++)
			a[i]=in.nextInt();

		System.out.println("Enter the Number to Search");
		num=in.nextInt();

		int k = Arrays.binarySearch(a,num);

		if(k>=0)
		System.out.println(num+ " is found at "+k+" index");
		else
		System.out.println(num+ " is not found in the array");

}
}