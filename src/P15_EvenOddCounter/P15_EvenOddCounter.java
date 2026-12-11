package P15_EvenOddCounter;
/*
Project description:
Write a program with a method named isEven that accepts an int argument. The method
should return true if the argument is even, or false otherwise. The program’s main method
should use a loop to generate 100 random integers. It should use the isEven method to
determine whether each random number is even, or odd. When the loop is finished, the
program should display the number of even numbers that were generated, and the number
of odd numbers.
*/

import HelperMethods.Methods;

public class P15_EvenOddCounter
{
    static void main(String[] args)
    {
        while (true)
        {
            //Generates 100 random integers from 0 to 99, and adds them to the total of evens/odds
            int evens = 0;
            int odds = 0;
            for (int idx = 1; idx <= 100; idx++)
            {
                int num = (int)(100 * Math.random());
                if (num % 2 == 0) { evens++; }
                else { odds++; }
            }
            
            //Prints out the results
            System.out.println("Total even numbers: " + evens);
            System.out.println("Total odd numbers: " + odds);
            
            
            
            //Asks if the user would like to run the program again
            if (!Methods.askYN("\nWould you like to run the program again? (y/n) ")) { return; }
        }
    }
    
}
