import java.util.Scanner;

public class IPAddressValidation {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // STEP 1: Prompt the user for the four octets
        System.out.println("Please enter the first octet:");
        int oct1 = scan.nextInt();

        System.out.println("Please enter the second octet:");
        int oct2 = scan.nextInt();

        System.out.println("Please enter the third octet:");
        int oct3 = scan.nextInt();

        System.out.println("Please enter the fourth octet:");
        int oct4 = scan.nextInt();

        // STEP 2: Store each octet in a variable
        // (Values are stored in oct1, oct2, oct3, and oct4 above)

        // STEP 3: Check each octet to see if it is valid
        // Valid octets must be between 1 and 254 (inclusive)
        boolean valid = true;

        if (oct1 <= 0 || oct1 >= 255) {
            System.out.println("Octet 1 is incorrect");
            valid = false;
        }
        if (oct2 <= 0 || oct2 >= 255) {
            System.out.println("Octet 2 is incorrect");
            valid = false;
        }
        if (oct3 <= 0 || oct3 >= 255) {
            System.out.println("Octet 3 is incorrect");
            valid = false;
        }
        if (oct4 <= 0 || oct4 >= 255) {
            System.out.println("Octet 4 is incorrect");
            valid = false;
        }

        // STEP 4: Display error messages or print the IP address
        if (valid) {
            System.out.println("IP Address: "
                    + oct1 + "." + oct2 + "." + oct3 + "." + oct4);
        }

        scan.close();
    }
}

