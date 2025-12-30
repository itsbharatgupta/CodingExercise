package exercise.inheritence;

class Parent5 {
	public void m1() {
		System.out.println("Parent: m1");
	}
}
abstract class Child5 extends Parent5{
	abstract public void m1();
}
public class InheritenceCase5 {

	public static void main(String[] args) {
		Parent5 p = new Child5() {
			
			@Override
			public void m1() {
				// TODO Auto-generated method stub
				
			}
		};
	}
}
