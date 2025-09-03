/*
Rahim Siddiq
May 05 2023
Geometry: n-sided regular polygon RegularPolygonClass.java 
*/

public class RegularPolygonClass
{
	// Private data fields: n = number of sides / double side = length of side / double x = x-coordinate / double y = y-coordinate
	private int n;
    private double side;
    private double x;
    private double y;

    // No-arg constructor with default values
    public RegularPolygonClass()
    {
        n = 3;
        side = 1;
        x = 0;
        y = 0;
    }

    // Constructor with specified number of sides and length of sides, centered at (0,0). Args for number of sides and length of sides
    public RegularPolygonClass(int n, double side)
    {
        this.n = n;
        this.side = side;
        this.x = 0;
        this.y = 0;
    }

    // Constructor with specified number of sides, length of sides, and x,y coordinates. Args for number of sides, length of sides and x,y coordinates
    public RegularPolygonClass(int n, double side, double x, double y)
    {
        this.n = n;
        this.side = side;
        this.x = x;
        this.y = y;
    }

    // Accessors followed by mutators for all fields
    public int getN()
    {
        return n;
    }

    public void setN(int n)
    {
        this.n = n;
    }

    public double getSide()
    {
        return side;
    }

    public void setSide(double side)
    {
        this.side = side;
    }

    public double getX()
    {
        return x;
    }

    public void setX(double x)
    {
        this.x = x;
    }

    public double getY()
    {
        return y;
    }

    public void setY(double y)
    {
        this.y = y;
    }

    // Calculate perimeter of polygon
    public double getPerimeter()
    {
        return n * side;
    }

    // Calculate area based on provided formula (n)(s^2) / 4(tan(pi/n))
    public double getArea()
    {
        return (n * Math.pow(side, 2)) / (4 * Math.tan(Math.PI / n));
    }

    // toString method for RegularPolygon class
    public String toString()
    {
        return "RegularPolygon{" + "n=" + n + ", side=" + side + ", x=" + x + ", y=" + y + '}';
    }
}