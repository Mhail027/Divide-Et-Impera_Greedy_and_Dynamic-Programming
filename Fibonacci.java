public class Fibonacci {
	private static final Integer MOD =  1000000007;
	/* base matrix = ((F2 F1)
	 *				  (F1 F0)) */
	private static final int[][] baseMatrix = {{1, 1}, {1, 0}};

	private Fibonacci() {
	}

	private static boolean isEven(final Long x) {
		return (x & 1) == 0;
	}

	private static int[][] multiplyMatrices(final int[][] a, final int[][] b) {
		if (a[0].length != b.length) {
			throw new IllegalArgumentException("columns nr of a != lines nr of b\n");
		}

		int[][] res = new int[a.length][b[0].length];
		for (int i = 0; i < a.length; ++i) {
			for (int j = 0; j < b[0].length; ++j) {
				for (int k = 0; k < b.length; ++k) {
					res[i][j] = (int) ((res[i][j] + (long) a[i][k] * b[k][j]) % MOD);
				}
			}
		}
		return res;
	}

	private static int[][] raiseMatrixAtPower(final int[][] matrix, final long pow) {
		if (pow == 1) {
			return matrix;
		} else if (isEven(pow)) {
			int[][] half = raiseMatrixAtPower(matrix, pow / 2);
			return multiplyMatrices(half, half);
		}
		return multiplyMatrices(matrix, raiseMatrixAtPower(matrix, pow - 1));
	}

	public static int getNthElement(final Long n) {
		if (n < 0) {
			return -1;
		} else if (n == 0) {
			return 0;
		} else if (n == 1 || n == 2) {
			return 1;
		}
		return raiseMatrixAtPower(baseMatrix, n - 1)[0][0];
	}

}