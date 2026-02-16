import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.IntStream;

public class Crypto {
	private static class Task {
		public static final String INPUT_FILE = "crypto.in";
		public static final String OUTPUT_FILE = "crypto.out";
		public static final Modulo modulo = new Modulo(1000000007);

		char[] string;
		char[] subseq;

		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				sc.nextLine();
				string = sc.next().toCharArray();
				sc.nextLine();
				subseq = sc.next().toCharArray();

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

		private int getAlphabetCardinality() {
			Set<Character> alphabet = new HashSet<>();
			for (char c : subseq) {
				alphabet.add(c);
			}
			return alphabet.size();
		}

		private long getResult() {
			int questionMarks = (int) IntStream.range(0, string.length)
											.map(i -> string[i])
											.filter(c -> c == '?')
											.count();
			int chars = getAlphabetCardinality();
			int worlds = modulo.pow(chars, questionMarks);
			int invChars = modulo.getMultiplicativeInverse(chars);

			/* apps[i][j] = appearances of subseq[0...i-1] in string[0...j-1]
			*
			* We need to memorize just 2 lines from the matrix, so:
			* 	first line => subseq[0...i-2] = prev world
			* 	second line => subseq[0...i-1] = curr world
			* */
			int[][] apps = new int[2][string.length + 1];
			Arrays.fill(apps[0], worlds); /* Special prev world for the first world. */
			for (int i = 1; i <= subseq.length; ++i) {
				apps[1][0] = 0;
				for (int j = 1; j <= string.length; ++j) {
					if (subseq[i - 1] == string[j - 1]) {
						apps[1][j] = modulo.add(apps[1][j - 1], apps[0][j - 1]);
					} else if (string[j - 1] == '?') {
						apps[1][j] = modulo.add(apps[1][j - 1],
												modulo.multiply(apps[0][j - 1], invChars));
					} else {
						apps[1][j] = apps[1][j - 1];
					}
				}

				/* Go at next world */
				int[] tmp = apps[0];
				apps[0] = apps[1];
				apps[1] = tmp; /* Save memory */
			}
			return apps[0][string.length];
		}
	}

	public static void main(String[] args) {
		new Task().solve();
	}
}