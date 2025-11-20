import java.io.*;
import java.util.*;
class Test
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		System.out.println("Enter File Name");
		String filename = in.nextLine();
		try
		{
			FileInputStream fin = new FileInputStream(filename);
			int c = 0;
			int b = fin.read();
			while(b!=-1)
			{
				System.out.print((char)b);
				c++;
				b=fin.read();
			}
			fin.close();
			System.out.println("\nFile Size = "+c);
		}
		catch(FileNotFoundException e)
		{
			System.out.println("File does not exists");
		}
		catch(IOException e)
		{
			System.out.println("IO Error");
		}
	}
}