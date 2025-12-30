package exercise.factory;

public class Multiplication implements Calculator {

	@Override
	public int apply(int a, int b) {
		return a * b;
	}

}
