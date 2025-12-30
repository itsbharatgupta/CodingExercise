package exercise.factory;

public class CalculateService {

	public static void main(String[] args) {
		CalculationFactory factory = new CalculationFactory();
		Calculator obj = factory.apply(Operation.ADD);
		System.out.println("Add= " + obj.apply(6, 3));
		obj = factory.apply(Operation.DIVIDE);
		System.out.println("DIVIDE= " + obj.apply(6, 3));
		obj = factory.apply(Operation.MULITPLY);
		System.out.println("MULTIPLY= " + obj.apply(6, 3));
		obj = factory.apply(Operation.SUBTRACTION);
		System.out.println("SUB= " + obj.apply(6, 3));
	}
}
