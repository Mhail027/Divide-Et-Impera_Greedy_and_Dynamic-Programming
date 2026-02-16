import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Walsh {
	private static class Task {
		public static final String INPUT_FILE = "walsh.in";
		public static final String OUTPUT_FILE = "walsh.out";

		int matrixIdx;
		int questions;
		int x;
		int y;

		PrintWriter pw;

		public void solve() {
			try {
				pw = new PrintWriter(OUTPUT_FILE);
				readInput();
				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}

		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				matrixIdx = sc.nextInt();
				questions = sc.nextInt();
				for (int i = 1; i <= questions; ++i) {
					x = sc.nextInt();
					y = sc.nextInt();
					writeOutput(getResult());
				}

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(int result) {
			pw.printf("%d\n", result);
		}

		private int getResult() {
			int bottomRightCnt = 0;
			int n = matrixIdx;

			while (n != 1) {
				/* Are we in bottom right square? */
				if (n / 2 < x && n / 2 < y) {
					bottomRightCnt++;
				}

				/* Determinate the coordinates for next matrix. */
				x = (x - 1) % (n / 2) + 1;
				y = (y - 1) % (n / 2) + 1;

				/* Go at next matrix. */
				n /= 2;
			}

			if ((bottomRightCnt & 1) == 0) {
				return 0;
			}
			return 1;
		}
	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
