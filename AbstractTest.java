abstract class Shape
{
	double dim1, dim2;
	Shape(double a, double b)
	{
		dim1=a;
		dim2=b;
	}
	abstract void area();
}
class Rectangle extends Shape
{
	Rectangle(double a, double b)
	{
		super(a,b);
	}
	void area ()
	{
		System.out.println("Area of Rectangle = "+(dim1*dim2));
	}
}
class Triangle extends Shape
{
	Triangle(double a, double b)
	{
		super(a,b);
	}
	void area ()
	{
		System.out.println("Area of Triangle = "+(dim1*dim2/2));
	}
}
class Circle extends Shape
{
	Circle(double a, double b)
	{
		super(a,b);
	}
	void area ()
	{
		System.out.println("Area of Circle = "+(3.14*dim1*dim1));
	}
}
class AbstractTest
{
	public static void main (String [] args)
	{
		Shape s;
		s = new Rectangle(25,36);
		s.area();
		s= new Triangle(42,56);
		s.area();
		s = new Circle(15,0);
		s.area();
	}
}
