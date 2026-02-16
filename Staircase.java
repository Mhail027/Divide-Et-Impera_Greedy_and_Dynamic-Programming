/***
 * <p> It takes n stairs until the top. Every time, you can either climb 1 or 2 steps.
 * In how many ways can you climb the staircase. </p>
 */
public class Staircase {
	private Staircase() {
	}

	public static int solve(long n) {
		if (n == 0) {
			return 0;
		}
		return Fibonacci.getNthElement(n + 1);
	}
}
