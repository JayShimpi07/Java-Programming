class Test1
{
	public static void main(String [] args)
	{
		Thread t1 = new Thread ();
		System.out.println(t1);

		System.out.println("Thread Name: "+t1.getName());
		System.out.println("Priority Name: "+t1.getPriority());

		t1.setName("Downloading");
		t1.setPriority(7);

		System.out.println(t1);
	}
}