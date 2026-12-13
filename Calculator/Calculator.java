import java.math.BigInteger;
public class Calculator {
	public BigInteger Fibonacci(BigInteger iterations, BigInteger digits, boolean untilDone) {
		if (iterations.compareTo(BigInteger.ONE) <= 0) {
			return iterations;
		}
		BigInteger a = new BigInteger("0"), b = new BigInteger("1"), temp;
		if (untilDone) {
			BigInteger i = new BigInteger("1");
			while (true) {
				temp = a.add(b);
				a = b;
				b = temp;
				if (b.toString().length() > digits.intValue()) {
					return b;
				}
				i = i.add(BigInteger.ONE);
			}
		} else {
			for (BigInteger i = BigInteger.TWO; i.compareTo(iterations) <= 0; i = i.add(BigInteger.ONE)) {
				temp = a.add(b);
				a = b;
				b = temp;
			}
			return b;
		}
	}
}

