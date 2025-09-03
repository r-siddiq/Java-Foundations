/*
Rahim Siddiq
May 19 2023
The TriangleGeometricObject class / GeometricObject subclass
*/

public class TriangleGeometricObjectClass extends GeometricObjectClass
{
	// Three double data fields with default values set to 1.0 to denote three sides of a triangle
	private double side1 = 1.0, side2 = 1.0, side3 = 1.0;
	
	// No arg constructor creates a default triangle geometric object 
	public TriangleGeometricObjectClass(){}
	
	// Constructor creates a triangle geometric object with specified lengths for sides
	public TriangleGeometricObjectClass(double side1,double side2,double side3)
	{
		this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
	}
	
	// A constructor that creates a triangle with the specified side1, side2, side3, color, and filled.
	public TriangleGeometricObjectClass(double side1, double side2, double side3, String color, boolean filled)
	{
        super(color, filled);	// super used to invoke the constructor of the super class
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
	
	// Accessors and mutator methods for all three data fields
    public double getSide1()
    {
    	return side1;
    }
    
    public void setSide1(double side1)
    {
    	this.side1 = side1;
    }

    public double getSide2()
    {
    	return side2;
    }

    public void setSide2(double side2)
    {
    	this.side2 = side2;
    }

    public double getSide3()
    {
    	return side3;
    }

    public void setSide3(double side3)
    {
    	this.side3 = side3;
    }

    // A method named getArea() that returns the area of this triangle uses override
    @Override
    public double getArea() 
    {
        double s = (side1 + side2 + side3) / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    // A method named getPerimeter() that returns the perimeter of this triangle uses override
    @Override
    public double getPerimeter()
    {
        return side1 + side2 + side3;
    }

    // toString() method returns a description for the triangle object
    @Override
    public String toString()
    {
        return super.toString() + " Triangle: side1 = " + side1 + " side2 = " + side2 + " side3 = " + side3;
    }
}
