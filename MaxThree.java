import java.util.*;
class MaxThree
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);

		System.out.println("Enter three numbers");
		int x = in.nextInt();
		int y = in.nextInt();
		int z = in.nextInt();

		if(x>y)
		{
			if(x>z)
			   System.out.println("Maximum = "+x);
			else
			    System.out.println("Maximum = "+z);
	    }
		else
		{
			if(y>z)
			    System.out.println("Maximum = "+y);
			else
			    System.out.println("Maximum = "+z);
	    }
 }

}