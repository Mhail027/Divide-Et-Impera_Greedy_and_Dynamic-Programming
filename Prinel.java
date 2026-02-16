import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Prinel {
	private static class Task {
		public static final String INPUT_FILE = "prinel.in";
		public static final String OUTPUT_FILE = "prinel.out";

		private int listSize;
		private int operations;
		private int[] target;
		private int[] points;

		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private int[] readIntArray(final Scanner sc, final Integer size) {
			int[] v = new int[size + 1];
			for (int i = 1; i <= size; ++i) {
				v[i] = sc.nextInt();
			}
			return v;
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				listSize = sc.nextInt();
				operations = sc.nextInt();
				target = readIntArray(sc, listSize);
				points = readIntArray(sc, listSize);

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(int result) {
			try {
				PrintWriter pw = new PrintWriter(OUTPUT_FILE);
				pw.printf("%d", result);
				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		/***
		 * @param x a number
		 * @return a list with all divisors of x (the divisors are not ordered)
		 */
		private List<Integer> getDivisors(int x) {
			List<Integer> divisors = new LinkedList<>();

			int i;
			for (i = 1; i * i < x; ++i) {
				if (x % i == 0) {
					divisors.addFirst(i);
					divisors.addFirst(x / i);
				}
			}
			if (i * i == x) {
				divisors.addFirst(i);
			}

			return divisors;
		}

		/**
		 * <p> Calculate min operations of all transformation 1 -> i,
		 * where i goes from 1 to max target </p>
		 *
		 * @return an array v, in which v[i] = minim number of operations
		 * 									   to go from 1 to i
		 */
		private int[] getMinOperationsArray() {
			/* Find max target */
			int maxTarget = Arrays.stream(target)
									.reduce(Math::max)
									.orElse(0);

			/* The max nr of operations to go from 1 to i is i - 1 */
			int[] minOperations = new int[maxTarget + 1];
			for (int i = 1; i <= maxTarget; ++i) {
				minOperations[i] = i - 1;
			}

			/* For every number, go through its divisors and check if we can
			 * improve something from future. */
			for (int i = 1; i < maxTarget; ++i) {
				for (int divisor : getDivisors(i)) {
					if (i + divisor <= maxTarget) {
						int prevMin = minOperations[i + divisor];
						int minWithCurrStep = minOperations[i] + 1;
						minOperations[i + divisor] = Math.min(prevMin, minWithCurrStep);
					}
				}
			}

			return minOperations;
		}

		private int getResult() {
			int[] minOperations = getMinOperationsArray();

			/* We go through more worlds. First world has first transformation.
			 * In the second one we have the first two and so on. We continue
			 * until the world in all transformations are available.
			 *
			 * maxPoints[i][j] = maximum nr of points having available the first ith
			 * 					 transformation and just j operations
			 * maxPoints[i][j] = max(max points without to do curr transformation,
			 * 						 max point doing the current transformation)
			 *
			 * So, we need just the current and previous world:
			 * 		first line => prev world
			 * 		second line => curr world
			 */
			int[][] maxPoints = new int[2][operations + 1];
			for (int i = 1; i <= listSize; ++i) {
				for (int j = 0; j <= operations; ++j) {
					int prevMax = maxPoints[0][j];
					int maxWithCurrTran = (j < minOperations[target[i]]) ? 0 :
										points[i] + maxPoints[0][j - minOperations[target[i]]];
					maxPoints[1][j] = Math.max(prevMax, maxWithCurrTran);
				}
				/* The current world becomes the previous one */
				int[] tmp = maxPoints[0];
				maxPoints[0] = maxPoints[1];
				maxPoints[1] = tmp;
			}
			return maxPoints[0][operations];
		}
	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
