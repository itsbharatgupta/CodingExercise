package exercise.factory;

public class Addition implements Calculator {

	@Override
	public int apply(int a, int b) {		
		return a + b;
	}

}
