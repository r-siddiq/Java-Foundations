/*
Rahim Siddiq
May 19 2023
The GeometricObject App
*/

import java.util.Scanner;

public class GeometricObjectApp 
{
	public static void main(String[] args)
	{
		Scanner input = new Scanner(System.in);

        System.out.print("Enter a value for side1 of the triangle, then press [Enter}: ");
        double side1 = input.nextDouble();
        System.out.print("Enter a value for side2 of the triangle, then press [Enter}: ");
        double side2 = input.nextDouble();
        System.out.print("Enter a value for side3 of the triangle, then press [Enter}: ");
        double side3 = input.nextDouble();

        System.out.print("Enter the color of the triangle, then press [Enter]: ");
        String color = input.next();

        System.out.print("Is the triangle filled? (type: true or false, then press [Enter]): ");
        boolean filled = input.nextBoolean();

        TriangleGeometricObjectClass triangle_1 = new TriangleGeometricObjectClass(side1, side2, side3, color, filled);

        System.out.println("The area of the triangle is: " + triangle_1.getArea());
        System.out.println("The perimeter of the triangle is: " + triangle_1.getPerimeter());
        System.out.println("The color of the triangle is: " + triangle_1.getColor());
        System.out.println("Is the triangle filled?: " + triangle_1.isFilled());
        input.close();
    }
}