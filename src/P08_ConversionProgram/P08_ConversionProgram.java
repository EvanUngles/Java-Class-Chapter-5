package P08_ConversionProgram;
/*
Project description:
Write a program that asks the user to enter a distance in meters. The program will then present
the following menu of selections:
    1. Convert to kilometers
    2. Convert to inches
    3. Convert to feet
    4. Quit the program
The program will convert the distance to kilometers, inches, or feet, depending on the user’s
selection. Here are the specific requirements:
    • Write a void method named showKilometers, which accepts the number of meters as
      an argument. The method should display the argument converted to kilometers. Convert
      the meters to kilometers using the following formula:
      kilometers = meters * 0.001
    • Write a void method named showInches, which accepts the number of meters as an
      argument. The method should display the argument converted to inches. Convert the
      meters to inches using the following formula:
      inches = meters * 39.37
    • Write a void method named showFeet, which accepts the number of meters as an
      argument. The method should display the argument converted to feet. Convert the
      meters to feet using the following formula:
      feet = meters * 3.281
    • Write a void method named menu that displays the menu of selections. This method
      should not accept any arguments.
    • The program should continue to display the menu until the user enters 4 to quit the program.
    • The program should not accept negative numbers for the distance in meters.
    • If the user selects an invalid choice from the menu, the program should display an error message.
*/

import HelperMethods.Methods;

public class P08_ConversionProgram
{
    //Returns the menu
    public static String menuOptions() {
        return "1. Convert to kilometers\n2. Convert to inches\n3. Convert to feet\n4. Quit the program";
    }
    
    //Returns the distance in kilometers
    public static void showKilometers(double meters) {
        System.out.printf("%.2f meters is %.2f kilometers", meters, (meters * 0.001));
    }
    //Returns the distance in inches
    public static void showInches(double meters) {
        System.out.printf("%.2f meters is %.2f inches", meters, (meters * 39.37));
    }
    //Returns the distance in feet
    public static void showFeet(double meters) {
        System.out.printf("%.2f meters is %.2f feet", meters, (meters * 3.281));
    }
    
    
    
    public static void main(String[] args)
    {
        while (true)
        {
            //Asks for the distance to convert
            double distance = Methods.askNum("Enter a distance in meters: ", 0.0, 10000.0);
            
            //Asks for the unit to convert to, then converts
            int choice = Methods.askInt(menuOptions()+"\nEnter your choice: ", 1,4);
            
            //Converts the units (or quits)
            if (choice == 1) { showKilometers(distance); }
            else if (choice == 2) { showInches(distance); }
            else if (choice == 3) { showFeet(distance); }
            else if (choice == 4) { return; }
            
            System.out.println("\n");
        }
    }
}
