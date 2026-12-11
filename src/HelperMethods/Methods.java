//I got tired of copy/pasting the same methods over and over, so I bundled them into a package
package HelperMethods;

import java.util.Scanner;

public class Methods
{
    private static final Scanner scanner = new Scanner(System.in);
    
    //Repeatedly asks the given question until the user puts in an integer between min and max
    public static int askInt(String question, int min, int max)
    {
        while (true)
        {
            try
            {
                System.out.print(question);
                double num = scanner.nextDouble();
                scanner.nextLine();
                
                if (min <= num && num <= max)
                {
                    if (num == (int)num) { return (int)num; }
                    System.out.println("Please enter a whole number");
                }
                else
                {
                    System.out.println("Please enter a number between "+min+" and "+max);
                }
            }
            catch (java.util.InputMismatchException _)
            {
                System.out.println("Please enter a number");
                scanner.nextLine();
            }
        }
    }
    
    
    
    //Repeatedly asks the given question until the user puts in a number between min and max
    public static double askNum(String question, double min, double max)
    {
        while (true)
        {
            try
            {
                System.out.print(question);
                double num = scanner.nextDouble();
                scanner.nextLine();
                
                if (min <= num && num <= max) { return num; }
                System.out.println("Please enter a number between "+min+" and "+max);
            }
            catch (java.util.InputMismatchException _)
            {
                System.out.println("Please enter a number");
                scanner.nextLine();
            }
        }
    }
    
    
    
    //Asks the given yes/no question until the user puts in 'y' or 'n'
    public static boolean askYN(String question)
    {
        while (true)
        {
            System.out.print(question);
            String response = scanner.nextLine().toLowerCase();
            
            System.out.println();
            if (response.startsWith("y")) { return true; }
            if (response.startsWith("n")) { return false; }
            System.out.println("Please enter either \"y\" (for yes) or \"n\" (for no)");
        }
    }
    
    
    
    //Asks the given question until the user puts in one of the accepted responses (not case sensitive)
    //Returns the index of the response in the list of accepted responses
    //Ex: for a true/false question, acceptedOptions could be {{"true","t","yes","y"}, {"false","f","no","n"}}
    public static int askInList(String question, String[][] acceptedOptions)
    {
        while (true)
        {
            System.out.print(question);
            String response = scanner.nextLine();
            
            for (int idx = 0; idx < acceptedOptions.length; idx++)
            {
                //Checks if the response equals any of the different versions of the current option
                for (String versionOfOption : acceptedOptions[idx])
                {
                    if (response.equalsIgnoreCase(versionOfOption)) { return idx; }
                }
            }
            
            System.out.println("That was not an option, please try again");
        }
    }
    
    //Simpler version of the askInList method with only one version for each accepted option
    public static int askInList(String question, String[] acceptedOptions)
    {
        while (true)
        {
            System.out.print(question);
            String response = scanner.nextLine();
            
            //Checks if the response matches any of the options
            for (int idx = 0; idx < acceptedOptions.length; idx++)
            {
                if (response.equalsIgnoreCase(acceptedOptions[idx])) { return idx; }
            }
            
            System.out.println("That was not an option, please try again");
        }
    }
}
