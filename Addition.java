import java.util.*;
class Addition
{
	public static void main(String [] args)
	{
		Scanner in = new Scanner (System.in);
		int x,y,add;

		System.out.println("Enter two numbers");

		x=in.nextInt();
		y=in.nextInt();

		add=x+y;

		System.out.println("Addition of " +x +" and " +y +" is " +add);
		System.out.println(+x +"+" + +y +"=" + +add);
}
}