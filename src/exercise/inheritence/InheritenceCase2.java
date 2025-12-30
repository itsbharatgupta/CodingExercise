package exercise.inheritence;

class Parent2 {
	public Object m1() {
		System.out.println("Parent: m1");
		return null;
	}
}
class Child2 extends Parent2{
	public String m1() {
		System.out.println("Child: m1");
		return null;
	}	
}
public class InheritenceCase2 {

	public static void main(String[] args) {
		Parent2 p = new Child2();
		p.m1();
		// child type allowed in overriding method. It is valid from 1.5 and invalid in 1.4 java
	}
}
