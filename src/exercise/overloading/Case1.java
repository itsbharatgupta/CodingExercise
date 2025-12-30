package exercise.overloading;

public class Case1 {

	public void m(String s) {
		System.out.println("String");
	}
	public void m(Object s) {
		System.out.println("Object");
	}
	
	public static void main(String[] args) {
		Case1 obj = new Case1();
		obj.m(null); // String will be called
	}
}
