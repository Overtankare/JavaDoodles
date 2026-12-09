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
				case "--iterations":
					opts.iterations = new BigInteger(args[++i]);
					break;
				case "--digits":
					opts.digits = new BigInteger(args[++i]);
				case "--seed":
					opts.seed = new BigInteger(args[++i]);
					break;
				case "-tf" when mode.equals("collatz"):
					opts.TrueFalse = true;
					break;
		}
	}
}

class Options {
	class Fibonacci {
		BigInteger iterations = 50;
		BigInteger digits = 500;
	}
	class Collatz {
		BigInteger seed = 100;
		boolean TrueFalse = false;
	}
}
