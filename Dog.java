//When Subclass object is created then the Default Constructor in Superclass is Called
class Apple
{
	Apple()
	{
		System.out.println("From Apple class Constructor");
	}
}
class Banana extends Apple
{
	Banana()
	{
		System.out.println("From Banana class Constructor");
	}
}
class Cat extends Banana
{
	Cat()
	{
		System.out.println("From Cat class Constuctor");
	}
}
class Dog extends Cat
{
	Dog()
	{
		System.out.println("From Dog class Constructor");
	}
	public static void main (String [] args)
	{
		Dog d = new Dog();
	}
}
