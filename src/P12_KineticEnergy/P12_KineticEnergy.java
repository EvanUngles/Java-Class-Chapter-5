package P12_KineticEnergy;
/*
Project description:
In physics, an object that is in motion is said to have kinetic energy. The following formula
can be used to determine a moving object’s kinetic energy:
    K_E = ½ mv^2
The variables in the formula are as follows: K_E is the kinetic energy, m is the object’s mass
in kilograms, and v is the object’s velocity, in meters per second.

Write a method named kineticEnergy that accepts an object’s mass (in kilograms) and
velocity (in meters per second) as arguments. The method should return the amount of
kinetic energy that the object has. Demonstrate the method by calling it in a program that
asks the user to enter values for mass and velocity.
*/

import HelperMethods.Methods;

public class P12_KineticEnergy
{
    //Returns the objects kinetic energy
    public static double kineticEnergy(double mass, double velocity)
    {
        return 0.5 * mass * Math.pow(velocity, 2);
    }
    
    
    
    public static void main(String[] args)
    {
        while (true)
        {
            //Asks for the mass and velocity
            double mass = Methods.askNum("Enter the mass: ", 0.0, 100000.0);
            double velocity = Methods.askNum("Enter the velocity: ", 0.0, 100000.0);
            
            //Calculates and prints the kinetic energy
            System.out.println("The kinetic energy is "+ kineticEnergy(mass, velocity) +" joules");
            
            
            
            //Asks if the user would like to run the program again
            if (!Methods.askYN("\nWould you like to run the program again? (y/n) ")) { return; }
        }
    }
}
