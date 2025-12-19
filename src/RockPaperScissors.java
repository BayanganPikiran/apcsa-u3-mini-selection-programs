import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {

        // STEP 1: Create a Scanner for user input
        Scanner keyboard = new Scanner(System.in);

        // STEP 2: Prompt the user for 0 (Rock), 1 (Paper), or 2 (Scissors)
        // IMPORTANT: We assume valid input per the spec. If you want validation,
        // add a range check (0–2) and reprompt as an optional enhancement.
        System.out.print("Rock (0), Paper (1), Scissors (2): ");
        int player = keyboard.nextInt();

        // STEP 3: Generate a random number 0..2 for the computer's choice
        // Math.random() returns [0.0, 1.0); multiplying by 3 gives [0.0, 3.0)
        // Casting to int truncates to 0, 1, or 2.
        int computer = (int) (Math.random() * 3);

        // STEP 4: Display both choices
        // NOTE: Using else-if ensures only one label prints even if input is invalid.
        System.out.print("You played ");
        if (player == 0) {
            System.out.print("rock.");
        } else if (player == 1) {
            System.out.print("paper.");
        } else if (player == 2) {
            System.out.print("scissors.");
        } else {
            System.out.print("an invalid option."); // optional clarity for out-of-range input
        }

        System.out.print(" The computer played ");
        if (computer == 0) {
            System.out.print("rock.");
        } else if (computer == 1) {
            System.out.print("paper.");
        } else { // computer can only be 0–2
            System.out.print("scissors.");
        }

        // STEP 5: Determine the winner using if-else logic
        // Draw if the choices match; otherwise check the three win conditions.
        if (player == computer) {
            System.out.println("\nIt is a draw!");
        } else if (
                (player == 0 && computer == 2) || // Rock beats Scissors
                        (player == 1 && computer == 0) || // Paper beats Rock
                        (player == 2 && computer == 1)    // Scissors beats Paper
        ) {
            System.out.println("\nYou win!");
        } else {
            System.out.println("\nThe computer wins!");
        }

        // STEP 6: Close the Scanner
        keyboard.close();
    }
}

