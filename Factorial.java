import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Reads whole numbers from an input file, calculates each factorial
 * recursively, and writes the results to an output file.
 *
 * @author  Carel Gumuyire
 * @version 1.0
 * @since   2026-11-28
 */
public final class Factorial {

    /**
     * Private constructor to prevent instantiation.
     *
     * @throws IllegalStateException Utility class
     */
    private Factorial() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Calculates the factorial of a whole number recursively.
     *
     * @param number The whole number to calculate the factorial of.
     * @return The factorial of the given number.
     */
    public static long recFactorial(final int number) {
        if (number == 0) {
            return 1;
        }
        return number * recFactorial(number - 1);
    }

    /**
     * Reads integers from input.txt, computes factorials,
     * and writes to output.txt.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(final String[] args) {
        final File inputFile = new File("input.txt");

        try (Scanner scanner = new Scanner(inputFile);
             FileWriter writer = new FileWriter("output.txt")) {

            while (scanner.hasNextLine()) {
                final String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }

                try {
                    final int number = Integer.parseInt(line);
                    if (number < 0) {
                        writer.write("Invalid input: negative number"
                                + System.lineSeparator());
                    } else {
                        final long result = recFactorial(number);
                        writer.write(result + System.lineSeparator());
                    }
                } catch (NumberFormatException error) {
                    writer.write("Invalid input: " + line
                            + System.lineSeparator());
                }
            }
            System.out.println("Calculation complete. Check output.txt.");

        } catch (IOException error) {
            System.out.println("Error processing file: " + error.getMessage());
        }
    }
}
