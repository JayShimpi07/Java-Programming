import java.util.*;
class Menu
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		do{
					System.out.println("How many times to execute?");
					int p= in.nextline()

					System.out.println("////MENU\\\\");
					System.out.println("1.AND");
					System.out.println("2.OR");
					System.out.println("3.NOT");
					System.out.println("4.EXIT");
					System.out.println("Enter your Choice");
					int n = in.nextInt();
					System.out.println("Enter Number 1");
					int x = in.nextInt();
					System.out.println("Enter Number 2");
					int y = in.nextInt();
					if(n==1)
					{
						if(x==10 && y==20)
							System.out.println("Numbers are 10 and 20");
						else
							System.out.println("Numbers are not 10 and 20");
					}
					if(n==2)
					{
						if(x==10 || y==20)
							System.out.println("Either of Number is 10 or 20");
						else
							System.out.println("Either of Number is not 10 or 20");
					}
					if(n==3)
					{
						if(x!=20)
							System.out.println("Numbers are not same");
						else
							System.out.println("Numbers are same");
					}
					if(n==4)
					{
						System.out.println("Thank You!!!");
						break;
					}

					p--;
			}while(p!=0);
	}
}

