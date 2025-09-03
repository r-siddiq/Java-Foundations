/*
Rahim Siddiq
June 02 2023
(Sum series)
*/

public class RecursiveSum
{
	public static void main (String[] args)
	{
		for (int i = 1; i <= 10; i++)
		{
			System.out.println("m(" + i + ") = " + sumSeries(i));
		}
	}

	public static double sumSeries(int i) 
	{
		// base case
		if (i == 0)
		{
			return 0;
		}
		// recursive case. Division uses floating point integers to promote elements
		return i / (2.0 * i + 1.0) + sumSeries(i - 1);
	}
}