interface Area
{
    void compute();
}
class Shape
{
	double dim1;
	double dim2;
	Shape (double a, double b)
	{
		dim1=a;
		dim2=b;
	}
}
class Rectangle extends Shape implements Area
{
	Rectangle (double a, double b)
	{
		super(a,b);
	}
	public void compute()
	{
		System.out.println("Area of Rectangle = "+(dim1*dim2));
	}
}
class Triangle extends Shape implements Area
{
	Triangle (double a, double b)
	{
		super(a,b);
	}
	public void compute()
	{
		System.out.println("Area of Triangle = "+(dim1*dim2/2));
	}
}
class InterfaceTest
{
	public static void main (String [] args)
	{
		Area a;
		a = new Rectangle(10,10);
		a.compute();
		a = new Triangle(10,9);
		a.compute();
	}
}