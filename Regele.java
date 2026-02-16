import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Regele {
	private static class Task {
		public static final String INPUT_FILE = "regele.in";
		public static final String OUTPUT_FILE = "regele.out";

		int[] cities;
		Queue<Integer> merchantsPerDays;

		public void solve() {
			readInput();
			writeOutput(getResult());
		}

		private void readInput() {
			try {
				Scanner sc = new Scanner(new File(INPUT_FILE));

				cities = new int[sc.nextInt()];
				for (int i = 0; i < cities.length; ++i) {
					cities[i] = sc.nextInt();
				}

				int questions = sc.nextInt();
				merchantsPerDays = new LinkedList<>();
				for (int i = 0; i < questions; ++i) {
					merchantsPerDays.add(sc.nextInt());
				}

				sc.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		private void writeOutput(Queue<Integer> result) {
			try {
				PrintWriter pw = new PrintWriter(OUTPUT_FILE);

				while (!result.isEmpty()) {
					pw.printf("%d\n", result.poll());
				}

				pw.close();
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}

		/**
		 * @param cityIdx index from left to right (>= 1)
		 * @return cost to activate left road of that city
		 */
		private int getLeftRoad(int cityIdx) {
			if (cities.length < 2 || cityIdx == 1) {
				return 0;
			}
			return cities[cityIdx - 1] - cities[cityIdx - 2];
		}

		/**
		 * @param cityIdx index from left to right (>= 1)
		 * @return cost to activate right road of that city
		 */
		private int getRightRoad(int cityIdx) {
			if (cities.length < 2 || cityIdx == cities.length) {
				return 0;
			}
			return cities[cityIdx] - cities[cityIdx - 1];
		}

		/***
		 * @param cityIdx index from left to right (>= 1)
		 * @return cost to activate that city
		 */
		private int getCityCost(int cityIdx) {
			return getLeftRoad(cityIdx) + getRightRoad(cityIdx);
		}

		/***
		 * <p>
		 * Complete the array maxMerchants at position (1, j).
		 * </p>
		 *
		 * @param maxMerchants matrix, where maxMerchants[i][j] = max number of merchants
		 *                     to get to the current world (in which must activate x cities),
		 *                     using just the first j ones (without to take in consideration
		 *                     right road of jth city)
		 *                     line 1 => curr world (activate x cities)
		 *                     line 0 => prev world (activate x - 1 cities)
		 * @param j col idx of the array
		 */
		private void findMaxMerchants(final int[][] maxMerchants, int j) {
			int maxWithoutLastTwoCities = maxMerchants[1][j - 1];
			int maxWithLastCity = getLeftRoad(j) + maxMerchants[0][j - 1];
			int maxWithSecondLastCity = j >= 2 ? getCityCost(j - 1) + maxMerchants[0][j - 2] : 0;
			maxMerchants[1][j] = Math.max(maxWithoutLastTwoCities,
										Math.max(maxWithLastCity, maxWithSecondLastCity));
		}

		/***
		 * @param maxMerchants vector, where maxMerchants[i] = max number of merchants
		 *                     needed to activate any i cities
		 * @param merchants number, which we have them
		 * @return x such that we can activate any x cities using the available
		 * 		   merchants, but not any x + 1 cities
		 */
		private int getMaxCities(final int[] maxMerchants, int merchants) {
			int left = 1;
			int right = cities.length;
			int maxCities = 0;

			while (left <= right) {
				int middle = (left + right) / 2;
				if (maxMerchants[middle] <= merchants) {
					left = middle + 1;
					maxCities = middle;
				} else {
					right = middle - 1;
				}
			}

			return  maxCities;
		}

		private Queue<Integer> getResult() {
			/* maxMerchantsArray[i] = max number of merchants to activate i cities */
			int[] maxMerchantsVector = new int[cities.length + 1];

			/* We'll go through more worlds. In the first world, we need to activate
			 * just 1 city. In the second one, 2 cities. In the third one, 3 cities.
			 * We continue until we need to activate all cities.
			 *
			 * maxMerchants[i][j] = max number of merchants to activate i cities
			 * 						from the first j ones, without taking in
			 * 						consideration the right road of jth city
			 *
			 * Value from position (i, j) can be calculated, using just ith world
			 * and the one previous of it. To save space, we save just curr and
			 * prev worlds
			 * 		line 1 => curr world
			 * `	line 0 => prev world
			 * */
			int[][] maxMerchantsMatrix = new int[2][cities.length + 1];
			for (int i = 1; i <= cities.length; ++i) {
				/* Complete current line from matrix */
				for (int j = i; j <= cities.length; ++j) {
					findMaxMerchants(maxMerchantsMatrix, j);
				}

				/* Found a new entry from vector */
				maxMerchantsVector[i] = maxMerchantsMatrix[1][cities.length];

				/* The current world becomes the previous one. */
				int[] tmp = maxMerchantsMatrix[0];
				maxMerchantsMatrix[0] = maxMerchantsMatrix[1];
				maxMerchantsMatrix[1] = tmp; /* Not allocate memory again */
			}

			Queue<Integer> res = new LinkedList<>();
			while (!merchantsPerDays.isEmpty()) {
				int merchants = merchantsPerDays.poll();
				res.add(getMaxCities(maxMerchantsVector, merchants));
			}
			return res;
		}
	}

	public static void main(String[] args) {
		new Task().solve();
	}
}