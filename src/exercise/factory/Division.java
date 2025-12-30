package exercise.factory;

public class Division implements Calculator {

	@Override
	public int apply(int a, int b) {
		return a / b;
	}

}
