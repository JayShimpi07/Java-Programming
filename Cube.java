import java.util.*;
class Cube
{
	public static void main(String [] args)
	{
		Scanner in = new Scanner(System.in);

		int n,s,c;

		System.out.println("Enter the number");
		n=in.nextInt();

		s=n*n;
		c=n*n*n;

		System.out.println("Square = "+s);
		System.out.println("Cube = "+c);
}
}
