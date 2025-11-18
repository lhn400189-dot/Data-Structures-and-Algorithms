/**
 * Class for computing Oddonacci numbers using an iterative approach.
 */
public class linearOddonacci {
    /**
     * Computes the n-th Oddonacci number using an iterative approach.
     *
     * @param n the position of the Oddonacci number to compute.
     * @return the n-th Oddonacci number.
     */
    public static int linearOddonacci(int n) {
        // Base cases for the first three Oddonacci numbers
        if (n == 1 || n == 2 || n == 3){
            return 1;
        }
        // Initialize the first three Oddonacci numbers
        int a = 1, b = 1, c = 1;
        // Compute the n-th Oddonacci number iteratively
        for (int i = 4; i <= n; i++) {
            int temp = a + b + c;
            a = b;
            b = c;
            c = temp;
        }
        // Return the n-th Oddonacci number
        return c;
    }
}
