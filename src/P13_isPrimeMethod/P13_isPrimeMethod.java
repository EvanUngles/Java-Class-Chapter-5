package P13_isPrimeMethod;
/*
Project description:
A prime number is a number that is evenly divisible only by itself and 1. For example, the
number 5 is prime because it can be evenly divided only by 1 and 5. The number 6, however,
is not prime because it can be divided evenly by 1, 2, 3, and 6.
Write a method named isPrime, which takes an integer as an argument and returns true if
the argument is a prime number, or false otherwise. Demonstrate the method in a complete
program.
*/

import HelperMethods.Methods;

public class P13_isPrimeMethod
{
    //Determines whether the given integer is a prime number
    public static boolean isPrime(int num)
    {
        //Handles the edge case of 1 not being considered prime
        if (num == 1) { return false; }
        
        //Checks if num is divisible by any number less than it
        for (int i = 2; i <= Math.sqrt(num); i++)
        {
            if (num % i == 0) { return false; }
        }
        return true;
    }
    
    
    
    public static void main(String[] args)
    {
        while (true)
        {
            //Asks for the number to check
            int num = Methods.askInt("Enter an integer: ", 0, 10000);
            
            //Checks if it's prime
            if (isPrime(num))
            {
                System.out.println(num+" is prime");
            }
            else
            {
                System.out.println(num+" is not prime");
            }
            
            
            
            //Asks if the user would like to run the program again
            if (!Methods.askYN("\nWould you like to run the program again? (y/n) ")) { return; }
        }
    }
    
}
