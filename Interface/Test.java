interface Sample
{
	void display();
	void show();
}
class Test implements Sample
{
	public void display()
	{
		System.out.println("Inside display method ");
	}
	public void show()
	{
		System.out.println("Inside show method ");
	}
	public static void main (String [] args)
	{
		Sample s;
		s=new Test ();
		s.display();
		s.show();
	}
}