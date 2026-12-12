import java.math.BigInteger;
public class Main {
	public BigInteger Fibonacci(iterations, digits, untilDone) {
		if (iterations <=1) {
			return iterations;
		}
		BigInteger a = 0, b = 1, temp;
		if (untilDone) {
			while (1) {
				BigInteger i = new BigInteger("1");
				temp = a + b;
				a = b;
				b = temp;
				if (b.toString().length() > digits.toString()) {
					return b;
				}
				i++;
			}
		} else {
			for (int i = 1; i <= iterations; i++) {
				temp = a + b;
				a = b;
				b = temp;
			}
		return b;
	}
}
