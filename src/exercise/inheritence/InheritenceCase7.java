//package exercise.inheritence;
//
//import java.io.FileNotFoundException;
//
//class Parent7 {
//	public void m1() throws Exception{
//		System.out.println("Parent: m1");
//	}
//	public void m2() {
//		System.out.println("Parent: m2");
//	}
//	public void m3() throws FileNotFoundException{
//		System.out.println("Parent: m3");
//	}
//	public void m4() throws FileNotFoundException{
//		System.out.println("Parent: m4");
//	}
//	public void m5() throws NullPointerException{
//		System.out.println("Parent: m5");
//	}
//	public void m6() {
//		System.out.println("Parent: m6");
//	}
//}
//class Child7 extends Parent7{
//	public void m1(){
//		System.out.println("Child: m1");
//	}
//	public void m2() throws Exception{
//		System.out.println("Child: m2"); // Parent class must throw same or its parent exception
//	}
//	public void m3() throws Exception{	// Exception is not compitable. Parent class must throw same or its parent exception
//		System.out.println("Child: m3");
//	}
//	public void m4() throws NullPointerException{ // all okay as run time exception
//		System.out.println("Child: m4");
//	}
//	public void m5() {
//		System.out.println("Child: m5");
//	}
//	public void m6() throws NullPointerException{
//		System.out.println("Child: m6");
//	}
//}
//public class InheritenceCase7 {
//
//	public static void main(String[] args) throws Exception {
//		Parent7 p = new Child7();
//		p.m1();
//	}
//}
