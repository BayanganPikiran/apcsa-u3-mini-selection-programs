import java.util.Scanner;

public class GradeOutput_Step4 {
    public static void main(String[] args) {

        // STEP 1: Prompt the user for a numeric grade
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter your grade as an integer: ");

        // STEP 2: Store the grade in a variable
        int grade = keyboard.nextInt();

        // STEP 3: Determine which range the grade falls into (store result)
        String letterGrade;

        if (grade >= 98) {                        // 98 or higher → A+
            letterGrade = "A+";
        } else if (grade >= 93) {                 // 93–97 → A
            letterGrade = "A";
        } else if (grade >= 90) {                 // 90–92 → A-
            letterGrade = "A-";
        } else if (grade >= 88) {                 // 88–89 → B+
            letterGrade = "B+";
        } else if (grade >= 83) {                 // 83–87 → B
            letterGrade = "B";
        } else if (grade >= 80) {                 // 80–82 → B-
            letterGrade = "B-";
        } else if (grade >= 78) {                 // 78–79 → C+
            letterGrade = "C+";
        } else if (grade >= 73) {                 // 73–77 → C
            letterGrade = "C";
        } else if (grade >= 70) {                 // 70–72 → C-
            letterGrade = "C-";
        } else if (grade >= 68) {                 // 68–69 → D+
            letterGrade = "D+";
        } else if (grade >= 63) {                 // 63–67 → D
            letterGrade = "D";
        } else if (grade >= 60) {                 // 60–62 → D-
            letterGrade = "D-";
        } else {                                  // Below 60 → F
            letterGrade = "F";
        }

        // STEP 4: Print the corresponding letter grade
        System.out.println(letterGrade);

        keyboard.close();
    }
}

