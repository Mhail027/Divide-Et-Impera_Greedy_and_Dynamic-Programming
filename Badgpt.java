import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Badgpt {
	private static class Task {
		public static final String INPUT_FILE = "badgpt.in";
		public static final String OUTPUT_FILE = "badgpt.out";
		public static final Integer MOD = 1000000007;

		public void solve() {
			int res = 1;

			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				while (sc.hasNext()) {
					sc.useDelimiter("[0-9]");
					char character = sc.next().charAt(0);

					sc.useDelimiter("[a-z\n]");
					long appearances = Long.parseLong(sc.next());

					if (character == 'n'  || character == 'u') {
						res = (int) ((long) res * Staircase.solve(appearances) % MOD);
					}
				}

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}

			writeOutput(res);
		}

		private void writeOutput(final int result) {
			try {
				PrintWriter pw = new PrintWriter(OUTPUT_FILE);
				pw.printf("%d", result);
				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

	}

	public static void main(String[] args) {
		new Badgpt.Task().solve();
	}

}