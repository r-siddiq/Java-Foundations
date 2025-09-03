/*
Rahim Siddiq
May 12 2023
The MyInteger App
*/

public class MyIntegerApp {
	
	public static void main(String[] args) {
	    MyIntegerClass n1 = new MyIntegerClass(5);
	    System.out.println("n1 is even? " + n1.isEven());
	    System.out.println("n1 is prime? " + n1.isPrime());
	    System.out.println("15 is prime? " + MyIntegerClass.isPrime(15));

	    char[] chars = {'3', '5', '3', '9'};
	    System.out.println(MyIntegerClass.parseInt(chars));

	    String s = "3539";
	    System.out.println(MyIntegerClass.parseInt(s));

	    MyIntegerClass n2 = new MyIntegerClass(24);
	    System.out.println("n2 is odd? " + n2.isOdd());
	    System.out.println("45 is odd? " + MyIntegerClass.isOdd(45));
	    System.out.println("n1 is equal to n2? " + n1.equals(n2));
	    System.out.println("n1 is equal to 5? " + n1.equals(5));
	  }
}