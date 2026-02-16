import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;
import java.util.stream.Stream;

public class Nostory {
	private static class Task {
		public static final String INPUT_FILE = "nostory.in";
		public static final String OUTPUT_FILE = "nostory.out";

		int taskNr;
		int listSize;
		int swaps;
		long[] a, b;


		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private long[] readLongArrayFromSc(final Scanner sc, int size) {
			long[] v = new long[size];
			for (int i = 0; i < size; ++i) {
				v[i] = sc.nextLong();
			}
			return v;
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				taskNr = sc.nextInt();
				listSize = sc.nextInt();
				if (taskNr == 2) {
					swaps = sc.nextInt();
				}
				a = readLongArrayFromSc(sc, listSize);
				b = readLongArrayFromSc(sc, listSize);

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(final long result) {
			try {
				PrintWriter pw = new PrintWriter(OUTPUT_FILE);
				pw.printf("%d", result);
				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		/***
		 * <p> Calculate the sum of biggest n numbers from the 2 lists. </p>
		 */
		private long getFirstTaskResult() {
			Stream<Long> streamA = Arrays.stream(a).boxed();
			Stream<Long> streamB = Arrays.stream(b).boxed();

			return Stream.concat(streamA, streamB)
						.sorted(Collections.reverseOrder())
						.limit(listSize)
						.reduce(Long::sum)
						.orElse(0L);
		}

		/***
		 * @return an array v, where v[i] =  max(a[i], b[i])
		 */
		private long[] getFirstPLaces() {
			long[] v = new long[listSize];
			for (int i = 0; i < listSize; ++i) {
				v[i] = Math.max(a[i], b[i]);
			}
			return v;
		}

		/***
		 * @return an array v, where v[i] = min(a[i], b[i])
		 */
		private long[] getSecondPlaces() {
			long[] v = new long[listSize];
			for (int i = 0; i < listSize; ++i) {
				v[i] = Math.min(a[i], b[i]);
			}
			return v;
		}

		private long getSecondTaskResult() {
			/* Sort in increasing order the first places. */
			long[] firstPlaces = Arrays.stream(getFirstPLaces())
										.sorted()
										.toArray();

			/* Sort in decreasing order the second places. */
			long[] secondPlaces = Arrays.stream(getSecondPlaces())
										.map(x -> -x)
										.sorted()
										.map(x -> -x)
										.toArray();

			/* Swap the minimum first place with max second place, while
			 * 		1. We have swaps available
			 * 		and
			 * 		2. The sum of first places will increase
			 *
			 * Before swap:
			 * pos i - (x, minFirstPlace) => x < minFirstPlace
			 * pos j - (y, maxSecondPlace) => maxSecondPlace < y
			 * => sum = y + minFirstPlace
			 *
			 * After swap:
			 * pos i - (x, maxSecondPlace)
			 * pos j - (y, minFirstPlace)
			 * => sum = y + maxSecondPlace
			 */
			for (int i = 0; i < swaps && firstPlaces[i] < secondPlaces[i]; ++i) {
				long tmp = firstPlaces[i];
				firstPlaces[i] = secondPlaces[i];
				secondPlaces[i] = tmp;
			}

			return Arrays.stream(firstPlaces).sum();
		}

		private long getResult() {
			if (taskNr == 1) {
				return getFirstTaskResult();
			}
			return getSecondTaskResult();
		}
	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
