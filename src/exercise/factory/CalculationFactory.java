package exercise.factory;

public class CalculationFactory {

	public Calculator apply(Operation op) {
		switch (op) {
		case ADD:
			return new Addition();
		case DIVIDE:
			return new Division();
		case MULITPLY:
			return new Multiplication();
		case SUBTRACTION:
			return new Subtraction();
		default:
			return null;
		}
	}

}
