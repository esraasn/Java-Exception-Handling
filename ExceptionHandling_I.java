import java.util.Scanner;
import java.util.InputMismatchException;

public class ExceptionHandling_I {

    public static int quotient(int numerator, int denominator)
            throws ArithmeticException {

        return numerator / denominator;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean continueLoop = true;

        do {
            try {
                System.out.println("First Integer: ");
                int numerator = input.nextInt();

                System.out.println("Second Integer: ");
                int denominator = input.nextInt();

                int result = quotient(numerator, denominator);

                System.out.printf("\nResult = %d / %d = %d\n",
                        numerator, denominator, result);

                continueLoop = false;
            }

            catch (ArithmeticException ex) {
                System.err.printf("\nException: %s\n", ex.toString());
                System.out.println("The denominator cannot be zero. Please try again.\n");
            }

            catch (InputMismatchException ex) {
                System.err.printf("\nException: %s\n", ex.toString());
                System.out.println("You must enter valid integers. Please try again.\n");
                input.nextLine();
            }

        } while (continueLoop);

        System.out.println("Program is terminated under normal conditions.");

        input.close();
    }
}