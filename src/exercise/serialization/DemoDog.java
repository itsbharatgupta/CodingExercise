package exercise.serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class DemoDog {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Dog d1 = new Dog();
		
		FileOutputStream fos = new FileOutputStream("/home/bharat/Documents/dog.ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(d1);
		oos.close();
		
		FileInputStream fis = new FileInputStream("/home/bharat/Documents/dog.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Dog d2 = (Dog)ois.readObject();
		System.out.println("i == " + d2.i + " j == " + d2.j 
				+ " k == " + d2.k + " l == " + d2.l + " m == " + d2.m);
		ois.close();
	}
}
