import java.util.Scanner;

public class Lottery {

    public static void main(String[] args) {

        // STEP 1: Create a Scanner for user input
        Scanner keyboard = new Scanner(System.in);

        // STEP 2: Prompt the user to enter a two-digit number
        // IMPORTANT: We assume valid two-digit input for this exercise.
        // (Optional enhancement: reprompt until 10–99.)
        System.out.print("Enter a two-digit number: ");
        int userGuess = keyboard.nextInt();

        // STEP 3: Generate a random TWO-DIGIT lottery number
        // IMPORTANT: Using 10–99 avoids the “leading zero” issue you’d get with 0–9.
        // Alternative: if you want 00–99, use int n=(int)(Math.random()*100) and print with %02d.
        int lottoNum = (int) (Math.random() * 90) + 10; // 10..99 inclusive

        // STEP 4: Break both numbers into first/second digits using division and modulus
        // NOTE:  tens digit = num / 10, ones digit = num % 10
        int userFirst = userGuess / 10;
        int userSecond = userGuess % 10;

        int lottoFirst = lottoNum / 10;
        int lottoSecond = lottoNum % 10;

        // STEP 5: Reveal the lottery number (for this practice program)
        System.out.println("The lotto number is: " + lottoNum);

        // STEP 6: Compare the user's guess to the lottery number
        // Order of checks matters to avoid double-awarding:
        // 1) Exact match → Jackpot
        // 2) Reverse order → $2,000
        // 3) Any single digit matches (any position) → $500
        // 4) Otherwise → No prize
        if (userGuess == lottoNum) {
            System.out.println("YOU GOT IT!!! You win the Jackpot of $10,000");
        } else if (userFirst == lottoSecond && userSecond == lottoFirst) {
            System.out.println("You got both digits correct (reverse order). You win $2,000");
        } else if (userFirst == lottoFirst || userFirst == lottoSecond ||
                userSecond == lottoFirst || userSecond == lottoSecond) {
            System.out.println("You got one digit correct. You win $500");
        } else {
            System.out.println("You did not win anything :(");
        }

        // STEP 7: Close the Scanner
        keyboard.close();
    }
}
