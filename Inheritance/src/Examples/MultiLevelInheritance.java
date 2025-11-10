package Examples;
class Rectangle		// Base class or Super class or Parent class
{
	int length,breadth;
	Rectangle(int length,int breadth)
	{
		this.length = length;
		this.breadth = breadth;
	}
	void area()
	{
		System.out.println("Area Of Rectangle - " + (length*breadth));
	}
}
class Triangle extends Rectangle	// Level - 1 class
{
	int base,height;
	Triangle(int length,int breadth,int base,int height)
	{
		super(length,breadth);
		this.base = base;
		this.height = height;
	}
	void area()
	{
		super.area();
		System.out.println("Area Of Triangle - " + (0.5*base*height));
	}
}
class Circle extends Triangle	// Derived class or Child class or sub-class
{
	int radius;
	Circle(int length,int breadth,int base,int height,int radius)
	{
		super(length,breadth,base,height); // calling derived class constructor to base class constructor
		this.radius = radius;
	}
	void area()
	{
		super.area();
		System.out.println("Area Of Circle - " + (3.14* radius * radius));
	}
}
public class MultiLevelInheritance {

	public static void main(String[] args) {
		
		Circle C = new Circle(10,20,30,40,5);
		C.area();
	}

}


