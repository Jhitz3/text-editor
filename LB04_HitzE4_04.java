package com.vogella.eclipse.ide.first;


	/*
	 * 
	 ( X ) You name your program LB0## LastnameE#_##, where you change the LastName to your own last name and ## for the labnumber.
	( X ) You program compiles without errors and warnings.
	( X ) Your program tells the user what the program does.
	( X ) Your program runs as indicated in the exercise, make sure you identify and address all the objectives in the exercise
	( X ) Your code is easy to read and made appropriate use of spaces, indentation, and blank lines. ALSO PROPER GRAMMMAR NO TYPOS AND GOOD SENTENCE CASE
	( X ) You followed the naming conventions and used a class name that starts with a capital letter, variable names that are full and descriptive and start with a lower case letter, and constant names that are in all capital letters.
	( X ) Your code is well documented and has javadoc style comments before the class and main method.
	           Comments need to be full and descriptive outlining the purpose of key elements in your code
	( X ) Your code is efficiently written.
	( X ) You are able to understand and explain any of the line items in your code.
	 
	 
	 
	Link Video: https://www.screencast.com/t/zQjELJtUs
	 
	*/

	import java.util.Scanner;
	
public class LB04_HitzE4_04 {

		   public static void main(String[] args) {
			   
		      try (Scanner scanner = new Scanner(System.in)) {
				int[][] player = new int[5][2]; //sets the number of players to 5

				for (int i = 0; i < player.length; i++) {

				int userInput = -1;
				
				//Ask the user to enter a valid input for the players jersey number
				while (!(userInput >= 0 && userInput <=99)) {
				System.out.println("Enter player " + (i+1) + "'s jersey number:");

				userInput = scanner.nextInt();
				
				}

				player[i][0] = userInput;
				userInput = -1;

				//Ask the user to enter a valid input for the players rating
				while (!(userInput >= 0 && userInput <= 10)) {
				System.out.println("Enter player " + (i+1) + "'s rating:");
				userInput = scanner.nextInt();
				}
				
				player[i][1] = userInput;

				System.out.println("");
				
				}

				System.out.println("ROSTER");

				for (int i=0; i < player.length; i++) {
				System.out.println("Player " + (i+1) + " -- Jersey number: " + player[i][0] + ", Rating: " + player[i][1]);
				
				}
				
				System.out.println();
					
				String userInput = "";
				//Print out menu options
				while(!(userInput.equals("q"))){
				System.out.println("MENU");
				System.out.println("u - Update player rating");
				System.out.println("a - Output players above a rating");
				System.out.println("r - Replace player");
				System.out.println("o - Output roster");
				System.out.println("q - Quit");
				System.out.println();
				System.out.println("Choose an option: ");

				//Checks for option "o"
				userInput = scanner.next();
				

				if(userInput.equals("o")) {
					System.out.println("ROSTER");

					for (int i=0; i < player.length; i++) {
						System.out.println("Player " + (i+1) + " -- Jersey number: " + player[i][0] + ", Rating: " + player[i][1]);
						System.out.println();
					}
				}
					
					//Checks for option "u"
					if(userInput.equals("u")) {
						System.out.println("Enter a jersey number:"); 
						int userInputU = scanner.nextInt();
						
						System.out.println("Enter a new rating for player:");
						int userInputRating = scanner.nextInt();
						
						for(int i=0; i < player.length; i++) {
							if (player[i][0] == userInputU){
								player[i][1] = userInputRating;
								break;
							}
						}
					
				}
				
					//Checks for option "a"
					if(userInput.equals("a")) {
						System.out.println("Enter a rating:");
						int rating = scanner.nextInt();
						
						System.out.println("ABOVE " + rating);
						
						for(int i = 0; i < player.length; i++) {
							if(player[i][1] > rating) {
								System.out.println("Player " + (i+1) + " -- Jersey number: " + player[i][0] + ", Rating: " + player[i][1]);
							}	
						}
						System.out.println();
					}
					
					
					//Checks for option "r"
					if(userInput.equals("r")) {
						System.out.println("Enter a jersey number:");
						int oldJerseyNum = scanner.nextInt();
						
						for (int i=0; i < player.length; i++) {
							if(player[i][0] == oldJerseyNum) {
								System.out.println("Enter a new jersey number:");
								int newJerseyNum = scanner.nextInt();
								
								System.out.println("Enter a rating for the new player:");
								int newRating = scanner.nextInt();
								
								player[i][0] = newJerseyNum;
								player[i][1] = newRating;
								break;
							}
						}
						
					}
					
					
					//Checks for option "q"
					if(userInput.equals("q")) {
						System.out.println("Goodbye");
						
						}
					}
			}
		  }
		}
