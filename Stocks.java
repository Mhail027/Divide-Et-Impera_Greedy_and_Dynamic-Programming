import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Stocks {
	private static class Stock {
		int currValue;
		int minValue;
		int maxValue;

		public Stock(int currValue, int minValue, int maxValue) {
			this.currValue = currValue;
			this.minValue = minValue;
			this.maxValue = maxValue;
		}

		public int getMaxProfit() {
			return maxValue - currValue;
		}

		public int getMaxLoss() {
			return currValue - minValue;
		}
	}

	private static class Task {
		public static final String INPUT_FILE = "stocks.in";
		public static final String OUTPUT_FILE = "stocks.out";

		int stocksNr;
		int initialMoney;
		int maxLoss;
		Stock[] stocks;

		int[][][] maxProfit;

		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				stocksNr = sc.nextInt();
				initialMoney = sc.nextInt();
				maxLoss = sc.nextInt();
				stocks = new Stock[stocksNr + 1];
				stocks[0] = new Stock(0, 0, 0);
				for (int i = 1; i <= stocksNr; i++) {
					stocks[i] = new Stock(sc.nextInt(), sc.nextInt(), sc.nextInt());
				}

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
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

		private int getMaxProfitWithCurrStock(final Stock stock, int currMoney, int currMaxLose) {
			/* Can we buy the  stock? */
			if (currMoney < stock.currValue || currMaxLose < stock.getMaxLoss()) {
				return 0;
			}

			int i = 0;
			int j = currMoney - stock.currValue;
			int k = currMaxLose - stock.getMaxLoss();

			return stock.getMaxProfit() + maxProfit[i][j][k];
		}

		private int getResult() {
			/* Remove the stocks which can have a bigger loss than the limit.
			 * Also, remove the stocks for which we do not have money for them. */
			stocks = Arrays.stream(stocks)
							.filter((s) -> s.getMaxLoss() <= maxLoss)
							.filter((s) -> s.currValue <= initialMoney)
							.toArray(Stock[]::new);
			stocksNr = stocks.length - 1;

			/* We'll go through more worlds. In the first world, we have just the first stock.
			* In the second one, we have the first two. In the third one, we have the first three.
			* We continue until we reach the world with all stocks.
			*
			* maxProfit[i][j][k] = the maximum profit from the ith world having
			* 					   a budget of j dollars and a maximum loss of k dollars
			* maxProfit[i][j][k] = max(max profit without buying the ith stock,
			* 					       max profit buying the ith stock)
			* So, we need just the current and the previous world:
			* 	line 0 => prev world
			* 	line 1 => curr world
			* */
			maxProfit = new int[2][initialMoney + 1][maxLoss + 1];
			for (int i = 1; i <= stocksNr; ++i) {
				for (int j = 1; j <= initialMoney; ++j) {
					for (int k = 1; k <= maxLoss; ++k) {
						int maxProfitPrevWorld = maxProfit[0][j][k];
						int maxProfitWithCurrStock = getMaxProfitWithCurrStock(stocks[i], j, k);
						maxProfit[1][j][k] = Math.max(maxProfitPrevWorld, maxProfitWithCurrStock);
					}
				}
				/* The current world becomes the previous one. */
				int[][] tmp = maxProfit[0];
				maxProfit[0] = maxProfit[1];
				maxProfit[1] = tmp; /* Use the same table, to not allocate again memory. */
			}

			return maxProfit[0][initialMoney][maxLoss];
		}
	}

	public static void main(String[] args) {
		new Task().solve();
	}
}
