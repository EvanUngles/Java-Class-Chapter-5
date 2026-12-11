package P17_RockPaperScissorsGame;
/*
Project description:
Write a program that lets the user play the game of Rock, Paper, Scissors against the com-
puter. The program should work as follows.
1. When the program begins, a random number in the range of 1 through 3 is generated. If
the number is 1, then the computer has chosen rock. If the number is 2, then the computer
has chosen paper. If the number is 3, then the computer has chosen scissors. (Don’t
display the computer’s choice yet.)
2. The user enters his or her choice of “rock”, “paper”, or “scissors” at the keyboard. (You
can use a menu if you prefer.)
3. The computer’s choice is displayed.
4. A winner is selected according to the following rules:
• If one player chooses rock and the other player chooses scissors, then rock wins. (The
rock smashes the scissors.)
• If one player chooses scissors and the other player chooses paper, then scissors wins.
(Scissors cuts paper.)
• If one player chooses paper and the other player chooses rock, then paper wins. (Paper
wraps rock.)
• If both players make the same choice, the game must be played again to determine
the winner.
Be sure to divide the program into methods that perform each major task.
*/

import HelperMethods.Methods;

public class P17_RockPaperScissorsGame
{
    public static void main(String[] args)
    {
        //The list of moves and their abreviation (for user input)
        final String[][] MOVES = {{"rock","r"},{"paper","p"},{"scissors","s"}};
        
        while (true)
        {
            while (true)
            {
                //Gets the computer's move and the player's move
                int computer = (int)(3 * Math.random());
                int player = Methods.askInList("Enter rock, paper, or scissors: ", MOVES);
                
                //Prints the computer's move
                System.out.println("Computer played: "+ MOVES[computer][0]);
                
                
                
                //Determines the winner
                if (player == computer)
                {
                    System.out.println("Tie");
                }
                else if (player == (computer + 1) % 3)
                {
                    System.out.println("You won!");
                    break;
                }
                else
                {
                    System.out.println("You lost");
                    break;
                }
            }
            
            
            
            //Asks if the user would like to run the program again
            if (!Methods.askYN("\nWould you like to run the program again? (y/n) ")) { return; }
        }
    }
}
