class CmdLine
{
	public static void main (String [] args)
	{
		System.out.println("Length of Command Line Arguments is "+args.length);
		System.out.println("Command Line Arguments are...");
		for(int i=0; i<args.length; i++)
		System.out.println(args[i]);
}
}
