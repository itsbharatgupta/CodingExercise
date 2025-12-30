package exercise.singleton;

public class EnumDemo {

	public static void main(String[] args) {
		EnumSingleton obj = EnumSingleton.INSTANCE;
		obj.setI(1);
	}
}
