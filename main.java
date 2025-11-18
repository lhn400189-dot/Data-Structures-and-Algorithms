import java.io.FileWriter;
import java.io.IOException;
/**
 * Main class to compute and log Oddonacci numbers using different methods.
 */
public class main {
    /**
     * The main method to execute the Oddonacci computations and log the results.
     *
     * @param args command-line arguments (not used).
     */
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("OddoOut.txt")) {
            // Log Linear Oddonacci Results
            for (int i = 5; i <= 200; i += 5) {
                long startTime = System.nanoTime();
                int result = linearOddonacci.linearOddonacci(i);
                long endTime = System.nanoTime();
                long duration = endTime - startTime;
                writer.write("Linear Oddonacci(" + i + ") = " + result + ", Time: " + duration + " ms\n");
            }
            for (int i = 5; i <= 200; i+=5) {
                long startTime = System.nanoTime();
                int result = tailRecursiveOddonacci.tailRecursiveOddonacci(i);
                long endTime = System.nanoTime();
                long duration = endTime - startTime;
                writer.write("tail Recursive Oddonacci(" + i + ") = " + result + ", Time: " + duration + " ms\n");
            }
            for (int i = 5; i <= 35; i+=5) {
                long startTime = System.nanoTime();
                int result = recursiveOddonacci.recursiveOddonacci(i);
                long endTime = System.nanoTime();
                long duration = endTime - startTime;
                writer.write("Recursive Oddonacci(" + i + ") = " + result + ", Time: " + duration + " ms\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
