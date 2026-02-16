/***
 * <p>
 * Field of integers modul n
 * </p>
 */
public class Modulo {
	public final Integer n;

	/***
	 * <p>
	 * Theorem
	 * Set of integers modulo n is a field just if n is a prime number.
	 * This happens because n must be coprime with every element from set.
	 * If a number x is not coprime with n, then would not have a multiplicative
	 * inverse modulo n.
	 * </p>
	 *
	 * <p>
	 * Proof
	 * Let c = gcd(x, n) and y = inverse of x modulo n;
	 * x * y = 1 modulo n
	 * x * y = n * k + 1, where k is from N
	 * x * y - n * k = 1
	 * c * a * y - c * b * k = 1;
	 * c * (a * y - b * k) = 1, where c and a * y - b * k are positive
	 * => c is a divisor of 1 => c = 1 => x and n are coprime
	 * </p>
	 *
	 * @param n a prime number
	 */
	public Modulo(final Integer n) {
		if (!isPrime(n)) {
			throw new IllegalArgumentException("n must be a prime number\n");
		}
		this.n = n;
	}

	/***
	 * @param x a number
	 * @return true, if x is prime
	 * 		   false, else
	 */
	private boolean isPrime(final Integer x) {
		if (x <= 1) {
			return false;
		} else if (x == 2) {
			return true;
		}

		for (int i = 3; (long) i * i <= x; i += 2) {
			if (x % i == 0) {
				return false;
			}
		}
		return true;
	}

	/***
	 * @param a positive number
	 * @param b positive number bigger or equal with a
	 * @return [x, y], so that x * a + y * b = gcd(a, b)
	 */
	private int[] extendedEuclidianAlgorithm(int a, int b) {
		if (b < a) {
			throw new IllegalArgumentException("b must be greater or equal with a\n");
		} else if (a <= 0) {
			throw new IllegalArgumentException("a and b must be positive numbers\n");
		}

		/* Base case */
		if (b % a == 0) {
			return new int[]{1, 0};
		}

		/* Call the algorithm again */
		int[] prevFactors = extendedEuclidianAlgorithm(b % a, a);
		int prevX = prevFactors[0];
		int prevY = prevFactors[1];

		/* Build the current factors from the previous ones.
		 *
		 * Let c = gcd(a, b) = gcd(b % a, a).
		 * prevX * (b mod a) + prevY * a = c
		 * prevX * (b - [b / a] * a) + prevY * a = c
		 * (prevY - prevX * [b / a]) * a + prevX * b = c
		 * => x = prevY - prevX * [b / a]
		 *    y = prevX
		 * */
		return new int[] {prevY - prevX * (b / a), prevX};
	}

	/***
	 * @param x number
	 * @return correspondent of x in the set of integers modulo n
	 */
	public int reduceToDomain(int x) {
		if (x >= 0) {
			return x % n;
		}
		return (n - Math.abs(x % n)) % n;
	}

	/***
	 * @param x number
	 * @return y, so that x + y = 0 modulo n
	 */
	public int getAdditiveInverse(int x) {
		x = reduceToDomain(x);
		return (n - x % n) % n;
	}

	/***
	 * @param x number
	 * @return y, so that x * y = 1 modulo n
	 */
	public int getMultiplicativeInverse(int x) {
		x = reduceToDomain(x);
		return extendedEuclidianAlgorithm(x, n)[0];
	}

	/***
	 * @param x addend
	 * @param y addend
	 * @return x + y modulo n
	 */
	@SuppressWarnings("SuspiciousNameCombination")
	public int add(int x, int y) {
		x = reduceToDomain(x);
		y = reduceToDomain(y);
		return (int) (((long) x + y) % n);
	}

	/***
	 * @param x minuend
	 * @param y subtrahend
	 * @return x - y modulo n
	 */
	@SuppressWarnings({"SuspiciousNameCombination", "unused"})
	public int subtract(int x, int y) {
		return add(x, getAdditiveInverse(y));
	}

	/***
	 * @param x multiplicand
	 * @param y multiplier
	 * @return x * y modulo n
	 */
	@SuppressWarnings("SuspiciousNameCombination")
	public int multiply(int x, int y) {
		x = reduceToDomain(x);
		y = reduceToDomain(y);
		return (int) (((long) x * y) % n);
	}

	/***
	 * @param x multiplicand
	 * @param y multiplier
	 * @return x / y modulo n <=> (x * multiplicative inverse of y) modulo n
	 */
	@SuppressWarnings("SuspiciousNameCombination")
	public int divide(int x, int y) {
		return multiply(x, getMultiplicativeInverse(y));
	}

	/**
	 * @param base integer
	 * @param exp positive number or 0
	 * @return (base ^ exp) modulo n
	 */
	public int pow(int base, int exp) {
		if (exp < 0) {
			return -1;
		} else if (exp == 0) {
			return 1;
		} else if (exp == 1) {
			return reduceToDomain(base);
		}

		if ((exp & 1) == 1) {
			int halfPow = pow(base, exp / 2);
			return multiply(base, multiply(halfPow, halfPow));
		}
		int halfPow = pow(base, exp / 2);
		return multiply(halfPow, halfPow);
	}
}
