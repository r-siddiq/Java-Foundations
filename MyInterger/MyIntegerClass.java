/*
Rahim Siddiq
May 12 2023
The MyInteger class
*/

public class MyIntegerClass
{
	// An int data field named value that stores the int value represented by this object.
    private int value;

    // A constructor that creates a MyInteger object for the specified int value.
    public MyIntegerClass(int value)
    {
    	this.value = value;
    }

    // A getter method that returns the int value.
    public int getValue()
    {
        return this.value;
    }

    // A method that returns true if the value in this object is even.
    public boolean isEven()
    {
        return isEven(this.value);
    }

    // A method that returns true if the value in this object is odd.
    public boolean isOdd()
    {
        return isOdd(this.value);
    }

    // A method that returns true if the value in this object is prime.
    public boolean isPrime()
    {
        return isPrime(this.value);
    }

    // A static method that returns true if the specified value is even.
    public static boolean isEven(int value)
    {
        return value % 2 == 0;
    }

    // A static method that returns true if the specified value is odd.
    public static boolean isOdd(int value)
    {
        return value % 2 != 0;
    }

    // A static method that returns true if the specified value is prime.
    public static boolean isPrime(int value)
    {
        if (value <= 1)
        {
            return false;
        }
        // Math.sqrt(): sqrt is a method in the Math class of java.lang value is passed as an argument.
        for (int i = 2; i <= Math.sqrt(value); i++)
        {
            if (value % i == 0)
            {
                return false;
            }
        }
        return true;
    }

    // A static method that returns true if the specified MyInteger object's value is even. (Takes myInteger object as an argument)
    public static boolean isEven(MyIntegerClass myInteger)
    {
        return myInteger.isEven();
    }

    // A static method that returns true if the specified MyInteger object's value is odd. (Takes myInteger object as an argument)
    public static boolean isOdd(MyIntegerClass myInteger)
    {
        return myInteger.isOdd();
    }

    // A static method that returns true if the specified MyInteger object's value is prime. (Takes myInteger object as an argument)
    public static boolean isPrime(MyIntegerClass myInteger)
    {
        return myInteger.isPrime();
    }

    // A method that returns true if the value in this object is equal to the specified value. (int value) would work, name change
    // to avoid confusion.
    public boolean equals(int valueEqual)
    {
        return this.value == valueEqual;
    }

    // A method that returns true if the value in this object is equal to the specified MyInteger object's value.
    public boolean equals(MyIntegerClass myInteger)
    {
        return this.value == myInteger.getValue();
    }

    // A static method that converts an array of numeric characters to an int value.
    public static int parseInt(char[] chars)
    {
    	// The method ParseInt uses the the parseInt method in the integer class of java.lang.
        return Integer.parseInt(new String(chars));
    }

    // A static method that converts a string into an int value.
    public static int parseInt(String s)
    {
    	// The method ParseInt uses the the parseInt method in the integer class of java.lang.
        return Integer.parseInt(s);
    }
}