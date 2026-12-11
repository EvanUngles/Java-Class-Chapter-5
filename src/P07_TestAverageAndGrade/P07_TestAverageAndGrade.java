package P07_TestAverageAndGrade;
/*
Project description:
Write a program that asks the user to enter five test scores. The program should display
a letter grade for each score and the average test score. Write the following methods in
the program:
• calcAverage—This method should accept five test scores as arguments and return the
  average of the scores.
• determineGrade—This method should accept a test score as an argument and return a
  letter grade for the score, based on the following grading scale:
        Score       Letter Grade
        90–100      A
        80–89       B
        70–79       C
        60–69       D
        Below 60    F
*/

import HelperMethods.Methods;

public class P07_TestAverageAndGrade
{
    //Calculates the average of all of the given test scores
    public static double calcAverage(double[] scores)
    {
        double total = 0.0;
        for (double score : scores)
        {
            total += score;
        }
        
        return total / scores.length;
    }
    
    //Determines the letter grade for the given score
    public static char determineGrade(double score)
    {
        if (score >= 90.0) { return 'A'; }
        if (score >= 80.0) { return 'B'; }
        if (score >= 70.0) { return 'C'; }
        if (score >= 60.0) { return 'D'; }
        return 'F';
    }
    
    
    
    public static void main(String[] args)
    {
        while (true)
        {
            //Asks for the test scores
            double[] scores = new double[5];
            for (int idx = 0; idx < scores.length; idx++)
            {
                scores[idx] = Methods.askNum(("Enter score #"+ idx+1 +": "), 0.0, 150.0);
                System.out.println("Grade: "+ determineGrade(scores[idx]));
            }
            
            //Prints the average and grade
            double average = calcAverage(scores);
            System.out.println("Average score: " + average);
            System.out.println("Grade: " + determineGrade(average));
            
            
            
            //Asks if the user would like to run the program again
            if (!Methods.askYN("\nWould you like to run the program again? (y/n) ")) { return; }
        }
    }
    
}
