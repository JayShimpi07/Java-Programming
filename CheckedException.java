import java.net.*;
class CheckedException
{
	public static void main (String [] args)
	{
		try
		{
			InetAddress address = InetAddress.getByName("www.google.com");
			System.out.println(address);
		}
		catch(UnknownHostException e)
		{
			System.out.println("Check Internet Connection");
		}
	}
}