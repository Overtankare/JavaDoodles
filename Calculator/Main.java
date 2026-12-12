import java.math.BigInteger;
public class Numbers {
	public static void main(String[] args) {
		Calculator calc = new Calculator();
		Options opts = new Options();
		String mode = "";
		for (int i = 0; i < args.length; i++) {
			switch(args[i]) {
				case "--fibonacci":
					mode = "fibonacci";
					break;
				case "--collatz":
					mode = "collatz";
					break;
				case "--iterations" when mode.equals("fibonacci"):
					opts.Fibonacci.iterations = new BigInteger(args[++i]);
					break;
				case "--digits" when mode.equals("fibonacci"):
					opts.Fibonacci.maxDigits = new BigInteger(args[++i]);
				case "--seed" when mode.equals("collatz"):
					opts.Collatz.seed = new BigInteger(args[++i]);
					break;
				case "-tf" when mode.equals("collatz"):
					opts.Colaltz.TrueFalse = true;
					break;
		}
	}
	if (mode.equals("fibonacci")) {
		Calculator.Fibonacci(opts.Fibonacci.iterations, opts.Fibonacci.digits, opts.Fibonacci.untilDone);
	}
}

class Options {
	class Fibonacci {
		BigInteger iterations = 50;
		BigInteger maxDigits = 500;
		boolean untilDone = false;
	}
	class Collatz {
		BigInteger seed = 100;
		boolean TrueFalse = false;
	}
}
