/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: The program displays a menu with four options. After the user selects an option, it shows a list of 
 * color names from the file colors.txt. The computer then randomly selects a color from this list, and the user is 
 * asked to guess it. This process repeats for three rounds. At the end, the program requests the student’s name, a 
 * brief self-description, and the due date in MM/DD/YY format. Finally, it outputs this information along with the 
 * number of correct guesses (out of three) to a file named EspGameResults.txt. 
 * Due: 09/15/2025
 * Platform/compiler: Java - Eclipse IDE, Command Prompt
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Corina Molina
*/

import java.util.Scanner;
import java.util.Random;
import java.io.*;

public class ESPGame 
{

	public static void main(String[] args) throws IOException
	{
		final int OPTION_16_COLORS = 16, OPTION_10_COLORS = 10, OPTION_5_COLORS = 5, ROUNDS = 3;
				String RESULTS_FILE = "EspGameResults.txt";
		
		int menuOption, colorLimit = 0, correctGuesses, targetIndex;
		boolean keepPlaying = true;
		String fileName, playAgain, userName, userDescription, dueDate, color = "", computerColor, userColor;
		
		Scanner input = new Scanner(System.in);
		Random rand = new Random();
		
		System.out.println("CMSC203 Assignment1: Test your ESP skills!");
		System.out.println("Welcome to ESP - extrasensory perception!");
		
		while(keepPlaying)
		{
			
			correctGuesses = 0; //Reset score each new game
			
			//Display menu
			System.out.println("Would you please choose one of the 4 options from the menu:\n");
			System.out.println("1- Read and display on the screen first 16 names of colors from a file colors.txt,\n"
					+ " so the player can select one of them names of colors.");
			System.out.println("2- Read and display on the screen first 10 names of colors from a file colors.txt,\n"
					+ " so the player can select one of them names of colors.");
			System.out.println("3- Read and display on the screen first 5 names of colors from a file colors.txt,\n "
					+ "so the player can select one of them names of colors.");
			System.out.println("4- Exit program");
			System.out.print("Enter the option: ");
			
			
									
			while(true)
			{
				if (input.hasNextInt())
					{
					menuOption = input.nextInt();
					input.nextLine(); //Clear end line
					if(menuOption >= 1 && menuOption <= 4)
						break;
					}
				else
				{
					System.out.print("Invalid option. Try again.");
				}
			}
			
			//In case is option 4 to Exit
			if(menuOption == 4)
			{
				 // Collect user details and write summary (with 0 rounds played this session)
                System.out.print("\nEnter your Name: ");
                userName = input.nextLine();
                System.out.print("Describe yourself: ");
                userDescription = input.nextLine();
                System.out.print("Due Date (MM/DD/YY): ");
                dueDate = input.nextLine();

                System.out.println("Username: " + userName);
                System.out.println("User Description: " + userDescription);
                System.out.println("Date: " + dueDate);

                PrintWriter writer = new PrintWriter(RESULTS_FILE);
                writer.println("Game Over");
                writer.println("You guessed 0 out of " + ROUNDS + " correctly.");
                writer.println("Due Date: " + dueDate);
                writer.println("\nUsername: " + userName);
                writer.println("User Description: " + userDescription);
                writer.println("Date: " + dueDate);
                writer.close();

                keepPlaying = false;
                break;
			}
			
			// Determine how many colors to show
            colorLimit = (menuOption == 1) ? OPTION_16_COLORS
                       : (menuOption == 2) ? OPTION_10_COLORS
                       : OPTION_5_COLORS;
		
            // Ask for filename, default to colors.txt if anything else
			System.out.print("Enter the filename: ");
			fileName = input.nextLine();
			if (!(fileName.equals("colors.txt"))) 
			{           
			    fileName = "colors.txt"; //due assignments expectations        
			}
			
			
			//Show list once
			System.out.println("\nThere are " + colorLimit + " colors from a file:");
			Scanner inputFile = new Scanner(new File(fileName));
			int count = 0;
			
			
			//Read the colors' name from the file until colorLimit
			while (inputFile.hasNextLine() && count < colorLimit) 
			{
                color = inputFile.nextLine();
                count++;
                System.out.println(count + " " + color);
            }
			inputFile.close();	
			
			//Play rounds
			for (int round = 1; round <= ROUNDS; round++)
			{	
				targetIndex = rand.nextInt(colorLimit) + 1; // 1 to colorLimit
				computerColor = "";
					    		    
				// Reopen file each round to find that index
                inputFile = new Scanner(new File(fileName));
                count = 0;
                while (inputFile.hasNextLine() && count < colorLimit) {
                    color = inputFile.nextLine();
                    count++;
                    if (count == targetIndex) {
                        computerColor = color;
                        break;
                    }
                }
                inputFile.close();
															
									
				System.out.println("\nRound " + round + "\n");
				System.out.println("I am thinking of a color.");
				System.out.println("Is it one of the list of colors above?");
				
				System.out.println("Enter your guess:");
				userColor = input.nextLine();
										
				System.out.println("\nI was thinking of: " + computerColor);
				
				if (userColor.equalsIgnoreCase(computerColor))
				{
					correctGuesses++;
				}
				
				
			}
			
			
			
	
			
			System.out.println("\nGame Over");
			System.out.println("You guessed " + correctGuesses + " out of " + ROUNDS + " colors correctly.\n");
			
			System.out.print("Would you like to continue a game? Type Yes/No: ");
			playAgain = input.nextLine();
			
					
		
		
		if(playAgain.equalsIgnoreCase("No"))
		{
			System.out.print("Enter your Name: ");
			userName = input.nextLine();
			System.out.print("Describe yourself: ");
			userDescription = input.nextLine();
			System.out.print("Due Date: ");
			dueDate = input.nextLine();
			System.out.println("\nUsername: "+ userName);
			System.out.println("User Description: " + userDescription);
			System.out.println("Date: " + dueDate);
			
			PrintWriter writer = new PrintWriter(RESULTS_FILE);
			writer.println("Game Over");
			writer.println("You guessed " + correctGuesses + " out of " + ROUNDS + " correctly.");
			writer.println("Due Date: " + dueDate);
			writer.println("Username: " + userName);
			writer.println("User Description: " + userDescription);
			writer.println("Date: " + dueDate);
			
			writer.close();
			
			keepPlaying = false;
		}
		
		}
		 
			
		input.close();

	}

}
