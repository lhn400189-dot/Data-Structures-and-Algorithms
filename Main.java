import java.io.*;
import java.util.EmptyStackException;

public class Main {
    public static void main(String[] args) {
        // Create a Calculator object
        Calculator calculator = new Calculator();
        try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {

            String line;
            // Read each line from the input file
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                // Skip empty lines
                if (line.isEmpty()) {
                    continue;
                }
                System.out.println("Evaluating expression: " + line);
                try {
                    // Evaluate the expression
                    int result = calculator.evaluate(line);
                    String output = line + " = " + result;
                    writer.write(output);
                    writer.newLine();
                    writer.newLine();
                    System.out.println("Result: " + output);
                } catch (EmptyStackException e) {
                    writer.write("Error evaluating expression: " + line);
                    writer.newLine();
                    writer.newLine();
                    System.err.println("Error evaluating expression: " + line);
                } catch (ArithmeticException e) {
                    writer.write("Arithmetic error in expression: " + line);
                    writer.newLine();
                    writer.newLine();
                    System.err.println("Arithmetic error in expression: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
