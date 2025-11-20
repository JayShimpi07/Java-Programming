class Date
{
	int day = 3;
	String month = "September";
	int year = 2022;

	void display()
	{
		System.out.println(day+"\t"+month+"\t"+year);
	}

	public static void main (String [] args)
	{
		Date d = new Date();
		d.display();
	}
}