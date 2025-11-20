import java.util.*;
import java.io.*;
class FastCopy
{
	public static void main (String [] args)
	{
		Scanner in = new Scanner (System.in);
		System.out.println("Enter Source File Name ");
		String source_file = in.nextLine();

		try
		{
			BufferedInputStream fin = new BufferedInputStream (new FileInputStream (source_file));

			System.out.println("Enter Destination File Name");
			String dest_file = in.nextLine();

			BufferedOutputStream fout = new BufferedOutputStream (new FileOutputStream (dest_file));
			System.out.println("File Copy is in Progress");

			long st_time = new Date().getTime();

			int b = fin.read();
			while(b!=-1)
			{
				fout.write((byte)b);
				b=fin.read();
			}
			fin.close();
			fout.close();
			long end_time = new Date().getTime();
			System.out.println("File Copied Successfully in "+(end_time-st_time)+ "ms" );
		}
		catch(FileNotFoundException e)
		{
			System.out.println("Can't Copy! Source File does not exists");
		}
		catch(IOException e)
		{
			System.out.println("IO Error");
		}
	}
}