import java.util.*;
class Test
{
	public static void main (String [] args)
	{
		Vector <Integer> v = new Vector <Integer> ();

		v.add(10);
		v.add(30);
		v.add(50);
		v.add(20);
		v.add(40);
		v.add(80);
		v.add(60);
		System.out.println(v);
		v.remove(3);
		System.out.println("After Removing element from 3rd Index ");
		System.out.println(v);
		v.set(3,100);
		System.out.println(v);
		System.out.println("Size of Vector "+v.size());

	}
}