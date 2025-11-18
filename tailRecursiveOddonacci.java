/**
 * Class for computing Oddonacci numbers using a tail-recursive approach.
 */
public class tailRecursiveOddonacci {
    /**
     * Computes the n-th Oddonacci number using a tail-recursive approach.
     *
     * @param n the position of the Oddonacci number to compute.
     * @return the n-th Oddonacci number.
     */
    public static int tailRecursiveOddonacci(int n) {
        return tailRecursiveOddonacci(n, 1, 1, 1);
    }

    /**
     * Helper method for tail-recursive Oddonacci computation.
     *
     * @param n the position of the Oddonacci number to compute.
     * @param a the (n-3)-th Oddonacci number.
     * @param b the (n-2)-th Oddonacci number.
     * @param c the (n-1)-th Oddonacci number.
     * @return the n-th Oddonacci number.
     */
    private static int tailRecursiveOddonacci(int n, int a, int b, int c) {
        // Base cases for the first three Oddonacci numbers
        if (n == 1) {
            return a;
        }
        if (n == 2) {
            return b;
        }
        if (n == 3) {
            return c;
        }
        // Tail-recursive call for the next Oddonacci number
        return tailRecursiveOddonacci(n - 1, b, c, a + b + c);
    }
}
