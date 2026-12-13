import java.math.BigInteger;
public class Main {
	public static void main(String[] args) {
		Calculator calc = new Calculator();
		Options opts = new Options();
		String mode = "";
		for (int i = 0; i < args.length; i++) {
			String arg = args[i];
			switch(arg) {
				case "--fibonacci":
					mode = "fibonacci";
					break;
				case "--collatz":
					mode = "collatz";
					break;
				case "--iterations":
					if (mode.equals("fibonacci")) {
						opts.fibonacci.iterations = new BigInteger(args[++i]);
					}
					break;
				case "--digits":
					if (mode.equals("fibonacci")) {
						opts.fibonacci.maxDigits = new BigInteger(args[++i]);
						opts.fibonacci.untilDone = true;
					}
					break;
				case "--seed":
					if (mode.equals("collatz")) {
						opts.collatz.seed = new BigInteger(args[++i]);
					}
					break;
				case "-tf":
					if (mode.equals("collatz")) {
						opts.collatz.TrueFalse = true;
					}
					break;
			}
		}
		if (mode.equals("fibonacci")) {
			BigInteger result = calc.Fibonacci(opts.fibonacci.iterations, opts.fibonacci.maxDigits, opts.fibonacci.untilDone);
			System.out.println(result);
		}
	}
}

class Options {
	Fibonacci fibonacci = new Fibonacci();
	Collatz collatz = new Collatz();
	class Fibonacci {
		BigInteger iterations = new BigInteger("50");
		BigInteger maxDigits = new BigInteger("500");
		boolean untilDone = false;
	}
	class Collatz {
		BigInteger seed = new BigInteger("100");
		boolean TrueFalse = false;
	}
}

