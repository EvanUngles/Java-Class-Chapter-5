package P05_FallingDistance;
/*
Project description:
When an object is falling because of gravity, the following formula can be used to determine
the distance the object falls in a specific time period:
    d = ½ gt^2
The variables in the formula are as follows: d is the distance in meters, g is 9.8, and t is the
amount of time, in seconds, that the object has been falling.
Write a method named fallingDistance that accepts an object’s falling time (in seconds) as
an argument. The method should return the distance, in meters, that the object has fallen
during that time interval. Demonstrate the method by calling it in a loop that passes the
values 1 through 10 as arguments, and displays the return value.
*/

import HelperMethods.Methods;

public class P05_FallingDistance
{
    //Calculates the distance that an object would fall in the given amount of time
    public static double fallingDistance(int time)
    {
        return 4.9 * Math.pow(time, 2);
    }
    
    
    public static void main(String[] args)
    {
        while (true)
        {
            //Runs the calculation for 1 second through 10 seconds
            for (int time = 1; time <= 10; time++)
            {
                System.out.printf("After "+time+" s, it will fall %.2f m \n", fallingDistance(time));
            }
            
            //Asks if the user would like to run the program again
            if (!Methods.askYN("\nWould you like to run the program again? (y/n) ")) { return; }
        }
    }
}
