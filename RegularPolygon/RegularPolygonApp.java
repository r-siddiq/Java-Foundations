/*
Rahim Siddiq
May 05 2023
Geometry: n-sided regular polygon
*/

public class RegularPolygonApp
{
	public static void main(String[] args)
	{
		// Title of program and description of program function to user
        System.out.println("======================================================================");
        System.out.println("===================== Geometry: n-sided polygon ======================");
        System.out.println("======================================================================");
        System.out.println("=== Program refers to the RegularPolygon class to create 3 polygon ===");
        System.out.println("----------------------------------------------------------------------");
        System.out.println();

		// Create 3 polygons to outlined specifications by using constructors. poly1 no args / poly2 2 args / poly3 4 args
		RegularPolygonClass poly1 = new RegularPolygonClass();
        RegularPolygonClass poly2 = new RegularPolygonClass(6, 4);
        RegularPolygonClass poly3 = new RegularPolygonClass(10, 4, 5.6, 7.8);

        // Print statements for polygon objects
        System.out.println("Polygon 1 - Perimeter: " + poly1.getPerimeter() + " Area: " + poly1.getArea());
        System.out.println("Polygon 2 - Perimeter: " + poly2.getPerimeter() + " Area: " + poly2.getArea());
        System.out.println("Polygon 3 - Perimeter: " + poly3.getPerimeter() + " Area: " + poly3.getArea());
    }
}