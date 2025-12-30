package exercise.inheritence;

class Parent3 {
	private void m1() {
		System.out.println("Parent: m1");
	}
}
class Child3 extends Parent3{
	public void m1() {
		System.out.println("Child: m1");
	}
}
public class InheritenceCase3 {

	public static void main(String[] args) {
		Parent3 p = new Child3();
		//p.m1(); // m1 from the type parent3 is not visible. change to visibility to protected
		Parent3 p3 = new Parent3();
//		p3.m1(); // m1 from the type parent3 is not visible. change to visibility to protected
		Child3 c3 = new Child3();
		c3.m1();
	}
}
