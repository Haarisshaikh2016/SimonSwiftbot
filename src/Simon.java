import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Simon {
	
	public static void main(String[] args) {
        
		//INITIALISING THE MAIN VARIABLE THAT WILL BE DISPLAYED EACH ROUND AND IN THE FINAL STRINGS
        int lives = 3;
        int score = 0;
        int round = 1;
        
        //A BOOLEAN VARIABLE THAT WHILE IT STAYS TRUE THE PROGRAM ALLOWS THE USER TO CONTINUE
        boolean continuePlaying = true;
        
        //THE BUTTONS AND LED COLOURS BEING SORTED INTO 2D ARRAYS SO THEY CAN BE EASILY CALLED UPON
        String[] buttons = {"A", "B", "X", "Y"};
        String[] leds = {"MIDDLE_RIGHT: RED", "BACK RIGHT: GREEN", "MIDDLE LEFT: BLUE", "BACK LEFT: YELLOW"};
        //NC MEANING "NO COLOUR" A NEW ARRAY WHERE LEDS ARENT ASSIGNED COLOURS FOR REQ 11.4/11.5
        String[] ledsnc = {"MIDDLE_RIGHT", "BACK RIGHT", "MIDDLE LEFT", "BACK LEFT"};
        
        //THE SCANNER THAT WILL BE ABLE TO PICK UP THE USERS INPUT
        Scanner scanner = new Scanner(System.in);
        
        //THIS CODE ALLOWS US TO GENERATE RANDOM NUMBERS WHEN IT IS CALLED UPON
        Random random = new Random();
        
        //WE USED AN ARRAY LIST OVER AN ARRAY AS WE NEED THE SIZE OF THE SEQUENCE ARRAY TO CHANGE
        //AND THIS IS MUCH EASIER TO DO IF WE USE AN ARRAY LIST AS AN ARRAY CANNOT CHANGE SIZE
        ArrayList<String> sequence = new ArrayList<>();
        
        //WELCOME TO THE GAME!!!
        System.out.println(" ░▒▓███████▓▒░▒▓█▓▒░▒▓██████████████▓▒░ ░▒▓██████▓▒░░▒▓███████▓▒░ ");
        System.out.println("░▒▓█▓▒░      ░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("░▒▓█▓▒░      ░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println(" ░▒▓██████▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("       ░▒▓█▓▒░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("       ░▒▓█▓▒░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("░▒▓███████▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░░▒▓█▓▒░░▒▓██████▓▒░░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("********************Welcome to the SIMON Game!********************");
        System.out.println("******************You have 3 lives. Let's begin!******************");
        
        //Getsequence
        while (lives > 0 && continuePlaying) {
        	//EACH ROUND THE ROUND NUMBER IS DISPLAYED ALONGSIDE THE LIVES AND THE SCORE
            System.out.println("\n### ROUND " + round + " ###");
            System.out.println("SCORE:" + score + " | LIVES:" + lives);
            
            //THIS MAKES THE GAME CONTROLS EASIER TO REMEMBER SO YOU KNOW WHAT TO PRESS
            System.out.println("\nTHESE ARE THE BUTTONS YOU NEED TO PRESS:");
            System.out.println("A = RED, B = GREEN, X = BLUE, Y = YELLOW");
            
            //THIS IF WILL FUNCTION UNDER CONDITION SCORE == ROUND - 1
            if (score == round - 1) {
            	//THIS CODE ADDS A RANDOM COLOUR TO THE SEQUENCE ARRAY LIST
            	//IT SELECTS OUT OF THE BUTTONS ARRAY TO FIND A RANDOM INTEGER BETWEEN
            	//THE START AND END OF THE BUTTONS ARRAY (0-3). THIS INCLUDES 4 VALUES
                sequence.add(buttons[random.nextInt(buttons.length)]);
            }
            
            //THIS IS WHERE THE SEQUENCE STARTS TON BE PRINTED
            System.out.println("\nWatch the sequence:");
            
            //THE CONDITION OF THIS FOR LOOP ALLOWS FOR THE VARIABLE "BUTTON" TO BE USED TO 
            //DESCRIBE EACH ELEMENT OF THE SEQUENCE ARRAY LIST TEMPORARILY,
            //THIS ALLOWS FOR THE LOOP TO DISPLAY EACH LED OUTPUT IN THE CLI BY LOOPING
            //EACH VALUE OVER AND OVER
            for (String button : sequence) {
            	//WE USE THIS METHOD THAT WE CREATED IN ORDER TO GET THE CORRECT VALUE FROM THE LEDS ARRAY
            	//THE FUNCTION WE CREATED AND USED HERE IS EXPLAINED LOWER DOWN WHERE WE DEFINED IT
            	//WE USE THE BUTTON VARIABLE IN THE FOR LOOP'S CONDITIONS TO USE THE ELEMENT OF THE SEQUENCE ARRAY LIST 
            	//THAT WE ARE CURRENTLY IN
                System.out.println("LED " + leds[getButtonIndex(button)]);
                try {
                    Thread.sleep(800); // Simulates a short pause between LED flashes
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        
        //inputcheck
        //HERE THE USERS INPUT (INPUTTING THE BUTTONS) WILL BE APPLIED TO A NEW ARRAYLIST SO THAT
        //THE INPUT CAN BE TAKEN AND CHECKED TO SEE IF THE USER REMEMBERS CORRECTLY
        System.out.println("\nRepeat the sequence:");
        //THE NEW ARRAY LIST IS DEFINED
        ArrayList<String> userSequence = new ArrayList<>();
        //HERE IT WILL MAKE THE DEFAULT VALUE OF THE CORRECTNESS "TRUE"
        boolean correct = true;
        
        //THIS FOR LOOP WILL ITERATE AS MANY TIMES AS THERE ARE VALUES WITHIN THE SEQUENCE ARRAY LIST
        for (int i = 0; i < sequence.size(); i++) {
            System.out.print("Press button: ");
            //HERE MULTIPLE FUNCTIONS ARE USED ON THE USER INPUT SCANNER THAT WAS CREATED
            //.NEXTLINE IS USED IN ORDER TO MOVE THE USER ENTRY FIELD TO A NEW LINE EACH TIME
            //.TRIM IS USEFUL AS IGNORES ADDED EMPTY SPACES BEFORE AND AFTER THE INPUT
            //.TOUPPERCASE WILL CONVERT THE VALUE OF THE USERINPUT TO A CAPITAL STRING SO IT IS CONSISTENT WITH THE OUTPUT BUTTONS
            String userInput = scanner.nextLine().trim().toUpperCase();
            
            //THIS CALLS UPON THE VALIDATION METHOD WE CREATED WE DECIDED TO CHANGE THE MEANING OF THIS SUBROUTINE
            //AS IT WOULD MAKE MORE SENSE TO ACTUALLY INVOLVE INPUT VALIDATION (SEE LOWER DOWN)
            if (!validateInput(userInput)) {
            	//THIS IS WHAT IS DISPLAYED FOR AN INVALID INPUT (NOTICE THE !)
                System.out.println("Invalid input. Please press A, B, X, or Y.");
                i--;//BECAUSE THE INPUT WAS INVALID WE GIVE THE USER ANOTHER CHANCE WITHOUT ANY ISSUES
                continue;
            }
            
            //THIS CODE HERE WILL ADD THE USER INPUTS COLLECTED FROM THE SCANNER AND ADD THEM TO THE
            //USER SEQUENCE ARRAY LIST THAT WE CREATED ABOVE
            userSequence.add(userInput);
            //HERE WE CHECK TO SEE IF EACH USER INPUT IS EQUAL TO EACH OF INDIVIDUAL ELEMENTS OF 
            //THE CURRENT SEQUENCE ARRAY LIST
            if (!userInput.equals(sequence.get(i))) {
            //IF THEY ARE NOT FALSE (AS THE SYNTAX STATES) THE LOOP BREAKS AND THE PROGRAM CONTINUES
                correct = false;
                break;
            }
            
        }
        //IF THE USER GETS THE INPUT CORRECT AND IT MATCHES UP TO THE SEQUENCE THEN A CONGRATULATORY STRING
        //IS OUTPUTTED AND THE SCORE IS INCREMENTED BY 1
        if (correct) {
            score++;
            for (int i = 0; i < 4; i++) {
            	System.out.print("\nLED " + ledsnc[i] + "= GREEN, ");
            }
            System.out.println("Correct! Sequence matched.");
        //IF NOT, THEN THE SCORE IS UNTOUCHED AND 1 LIFE IS DEDUCTED
        //A STRING WILL ALSO BE PRINTED TO SHOW THE USER IS WRONG AND INFORM THEM OF REMAINING LIVES
        } else {
            lives--;
            for (int i = 0; i < 4; i++) {
                System.out.print("\nLED " + ledsnc[i] + "= RED, ");
                }
            System.out.println("Incorrect! You have " + lives + " lives remaining.");
        }
        //inputcheck
        
        //HERE, EVERY 5 ROUNDS THE USERS WILL BE ASKED IF THEY WANT TO CONTINUE AND CAN INPUT
        //YES OR NO TO CHOOSE
        if (round % 5 == 0) {
            System.out.println("Do you want to continue to the next round? (yes/no)");
            String userChoice = scanner.nextLine().trim().toLowerCase();
            if (userChoice.equals("no")) {
            	//IF THEY CHOOSE NO THIS VARIABLE BECOMES FALSE AND THIS MEANS THE GAME WILL BEGIN ITS
            	//TERMINATION PATH
                continuePlaying = false;
                performMovement(score);
                System.out.println("\nYour final score was: " + score);
                System.out.println("And you made it to Round: "+ round);
                System.out.println("\nSee you again, Champ!");
            }
        }
        
        round++; // Move to the next round

        if (lives == 0) {
        	performMovement(score);
        	System.out.println("\nYour final score was: " + score);
            System.out.println("And you made it to Round: "+ round);
            System.out.println("\nGAME OVER!");
        }
        }

        scanner.close();
    }

        //HERE WE HAVE CHANGED THE MEANING OF THE VALIDATE INPUT METHOD AS WE BELIEVED IT WOULD BE BETTER TO
		//HAVE IT ACTUALLY INVOLVE INPUT VALIDATION AND IT WAS MORE EFFICIENT TO MERGE THE ORIGINAL METHOD
		//WITH THE MAIN SOURCE CODE OF THE GAME LOGIC
        public static boolean validateInput (String input) {
        	//HERE, IT USES .EQUALS TO ENSURE EACH VALUE EQUALS THE VALID BUTTON VALUES. || THIS MEANS "OR"
            return input.equals("A") || input.equals("B") || input.equals("X") || input.equals("Y");
        }
       
        //THIS METHOD IS USED IN THE MAIN CODE SO WE CAN ACCURATELY DISPLAY EACH LED COLOUR TO EMULATE
        //THE FLASHING OF THE LIGHT/DISPLAYING OF THE SEQUENCE
        //DEPENDING ON WHAT THE SEQUENCE WANTS TO OUTPUT, IT ALLOWS FOR THE CONVERSION BETWEEN
        //THE BUTTON VALUES (A,B,X,Y) AND INTEGERS THAT CAN BE USED AS POSITIONAL VALUES FOR ARRAYS OF 4
        public static int getButtonIndex(String button) {
            switch (button) {
                case "A":
                    return 0; // RED
                case "B":
                    return 1; // GREEN
                case "X":
                    return 2; // BLUE
                case "Y":
                    return 3; // YELLOW
                default:
                    return -1; // Invalid
            }
        
    }
        public static void performMovement(int score) {

        	int speed; 

        	if (score >= 5) {
        		
        		speed = score * 10;
        		System.out.println("\nSWIFTBOT MOVING IN A V SHAPE FOR VICTORY AT SPEED " + speed);

        		for (int i = 0; i <= 30; i++) {
        			System.out.println(" ".repeat(i) + "\\");
        			try {
        				Thread.sleep(speed);
        			} catch (InterruptedException e) {
        				e.printStackTrace();
        			}
        		}
        		
        		for (int i = 30; i >= 0; i--) {
        			System.out.println(" ".repeat(i) + "/");
        			try {
        				Thread.sleep(speed);
        			} catch (InterruptedException e) {
        				e.printStackTrace();
        			}
        		}
        		
        		
        	} else {
        		System.out.println("\nSWIFTBOT MOVING IN L SHAPE FOR LOSS AT SPEED 20:");
        		speed = score * 10;
        		for (int i = 0; i <= 30; i++) {
        			System.out.println("\n|");
        			try {
        				Thread.sleep(20);
        			} catch (InterruptedException e) {
        				e.printStackTrace();
        			}
        		} 
        		
        		for (int i = 0; i <= 15; i++) {
        			System.out.print("___");
        			try {
        				Thread.sleep(20);
        			} catch (InterruptedException e) {
        				e.printStackTrace();
        			}
        		}

        	}
        }
}