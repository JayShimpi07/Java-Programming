import java.util.*;
class MethodsOfArrayList
{
	public static void main (String [] args)
	{
		ArrayList <Integer> al = new ArrayList <Integer> ();

		al.add(10);
		al.add(20);
		al.add(30);
		al.add(10);
		al.add(50);
		System.out.println(al);
		System.out.println("Deleted Number is : "+al.remove(3));
		System.out.println(al);
		System.out.println(al.contains(50));
	}
}