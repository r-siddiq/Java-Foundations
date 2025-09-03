/*
Rahim Siddiq
May 19 2023
GeometricObject class / GeometricObject superclass
*/

public class GeometricObjectClass
{
	private String color = "white";	// Default color set to white
	private boolean filled = false; // Default fill status set to false
	
	// No arg constructor to create a default geometric object
	public GeometricObjectClass(){}
	
	// Constructor creates a geometric object with specified color and fill value
	public GeometricObjectClass(String color, boolean filled)
	{
		this.color = color;
		this.filled = filled;
	}
	
	// Getter for color, returns color of object
	public String getColor()
	{
		return color;
	}
	
	// Setter for color, returns nothing, allows color of object to be set, accepts string arg for color
	public void setColor(String color)
	{
		this.color = color;
	}
	
	// Getter for filled. Returns boolean value for filled status of the object
	public boolean isFilled()
	{
		return filled;
	}
	
	// Setter for filled. Returns nothing, allows for the status of filled to be set, accepts boolean arg for filled
	public void setFilled(boolean filled)
	{
		this.filled = filled;
	}
	
	// Added so signitures of methods could be referenced in triangle subclass otherwise @Override will not function there
	public double getPerimeter(){return 0.0;}
	public double getArea(){return 0.0;}
	
	// The toString() method used to display status of the object
	@Override
	public String toString()
	{
		return "color: " + color + " filled: " + filled;
	}
}
