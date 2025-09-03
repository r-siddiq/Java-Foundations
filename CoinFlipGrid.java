/*
Rahim Siddiq
Apr 28 2023
Game: Nine heads and tails
*/

import java.util.Scanner;

public class CoinFlipGrid
{
    public static void main(String[] args)
    {
        // Program variables - Create a variable to store user input and a 3x3 integer matrix
        int numChoice = 0;
        int [][] matrixHT = new int[3][3];

        // Title of program and description of program function to user
        System.out.println(" ====================================================================");
        System.out.println(" ============== Heads or Tails: 3x3 Matrix Outcomes  ================");
        System.out.println(" ====================================================================");
        System.out.println("     This program creates a grid for the 512 possible conbinations   ");
        System.out.println("         of flipping 9 coins and displays them in a 3x3 matrix       ");
        System.out.println(" --------------------------------------------------------------------");
        System.out.println();

        // Scanner object for input
        Scanner input = new Scanner(System.in);

        // User input
        System.out.print(" Enter a number between 0 and 511: ");
        numChoice = input.nextInt();
        
        // Keep input in range
        while(numChoice < 0 || numChoice > 511)
        {
        		System.out.print(" Please make sure the number is between 0 and 511. Please re-enter: ");
        		numChoice = input.nextInt();
        }
        
        // For loop takes the user input and uses the % operator to populate the arrays with 0 or 1
        for (int i = 2; i >= 0; i--)
        {
        	for (int j = 2; j >= 0; j--)
            {
                matrixHT[i][j] = ((numChoice % 2) == 0 ? 0 : 1);
                numChoice = numChoice / 2;
            }
        }

        // Print the matrix for 0 in % division print H, for 1 print T
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if (matrixHT[i][j] == 0)
                {
                    System.out.print(" H ");
                }
                else
                {
                    System.out.print(" T ");
                }
            }
            System.out.println();
        }

        // Close the Scanner to prevent resource leak
        input.close();
    }
}