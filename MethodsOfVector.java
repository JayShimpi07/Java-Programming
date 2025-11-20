import java.util.*;
class MethodsOfVector
{
	public static void main (String [] args)
	{
		Vector <Integer> v = new Vector <Integer>();

		System.out.println(v);
		System.out.println("Capacity = "+v.capacity());
		System.out.println("Size = "+v.size());
		System.out.println("------------------------------------------------------------------");

		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
		v.add(50);
		v.add(60);
		v.add(70);
		v.add(80);
		v.add(90);
		v.add(100);
		v.add(110);
		v.add(2,1234);

		System.out.println(v);
		System.out.println("Capacity = "+v.capacity());
		System.out.println("Size = "+v.size());
		System.out.println(v.contains(50));
		System.out.println(v.indexOf(50));
		System.out.println(v.remove(5));
		System.out.println(v);
		System.out.println(v.get(1));
		v.set(1,700);
		System.out.println(v);
		v.removeAllElements();
		System.out.println(v);
		System.out.println(v.isEmpty());



	}
}