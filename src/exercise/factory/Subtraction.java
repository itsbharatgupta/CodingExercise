package exercise.factory;

public class Subtraction implements Calculator {

	@Override
	public int apply(int a, int b) {
		return a - b;
	}

}
