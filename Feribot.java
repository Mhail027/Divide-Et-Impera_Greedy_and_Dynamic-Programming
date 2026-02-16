import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Feribot {
	private static class Task {
		public static final String INPUT_FILE = "feribot.in";
		public static final String OUTPUT_FILE = "feribot.out";

		int carsNr;
		int ferriesNr;
		long[] weights;

		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				carsNr = sc.nextInt();
				ferriesNr = sc.nextInt();
				weights = new long[carsNr];
				for (int i = 0; i < carsNr; i++) {
					weights[i] = sc.nextLong();
				}

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(long result) {
			try {
				PrintWriter pw = new PrintWriter(OUTPUT_FILE);
				pw.printf("%d", result);
				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		/***
		 * <p> Verify if we can impose the received max cost for ferries.</p>
		 *
		 * @param maxCost the max weight which a ferry can hold
		 * @return true, if we can put the cars on ferries, without a ferry to go over max cost
		 * 		   false, else
		 */
		private boolean isValidMaxCost(long maxCost) {
			/* Check if a car weights more than the max cost of a ferry */
			if (Arrays.stream(weights).filter((w) -> w <= maxCost).count() < carsNr) {
				return false;
			}

			/* Verify if we can put the cars on ferries and not go over the max cost. */
			int currFerryIdx = 1;
			long currCost = 0;
			for (long weight : weights) {
				/* Go on next ferry? */
				if (maxCost < currCost + weight) {
					currFerryIdx++;
					currCost = weight;
				} else {
					currCost += weight;
				}

				/* We have enough ferries?  */
				if (ferriesNr < currFerryIdx) {
					return false;
				}
			}
			return true;
		}

		private long getResult() {
			/* The minim value of max(costs of ferries) is in the interval [left, right]. */
			long left = Arrays.stream(weights).max().orElse(0);
			long right = Arrays.stream(weights).sum();
			long minMax = 0;

			/* Divide and Impera approach. */
			while (left <= right) {
				long middle = (left + right) / 2;
				if (isValidMaxCost(middle)) {
					right = middle - 1;
					minMax = middle;
				} else {
					left = middle + 1;
				}
			}
			return left;
		}
	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
