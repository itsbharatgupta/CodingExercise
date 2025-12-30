package exercise.inheritence;

class Parent {
	public void m1() {
		System.out.println("Parent: m1");
	}
}
class Child extends Parent{
	public void m1() {
		System.out.println("Child: m1");
	}
	public void m2() {
		System.out.println("Child: m2");
	}	
}
public class InheritenceCase1 {

	public static void main(String[] args) {
		Parent p = new Child();
		p.m1(); // child version will be called
//		p.m2(); // m2() is undefined for type Parent
	}
}
