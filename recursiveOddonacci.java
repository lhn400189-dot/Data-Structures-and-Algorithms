/**
 * Class for computing Oddonacci numbers using a simple recursive approach.
 */
public class recursiveOddonacci {
    /**
     * Computes the n-th Oddonacci number using a simple recursive approach.
     *
     * @param n the position of the Oddonacci number to compute.
     * @return the n-th Oddonacci number.
     */
    public static int recursiveOddonacci(int n){
        // Base cases for the first three Oddonacci numbers
        if (n == 1 || n == 2 || n == 3){
            return 1;
        }
        // Recursive computation of the n-th Oddonacci number
        return recursiveOddonacci(n-1) + recursiveOddonacci(n-2) + recursiveOddonacci(n-3);
    }

}
