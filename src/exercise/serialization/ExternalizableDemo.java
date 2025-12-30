package exercise.serialization;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ExternalizableDemo {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Cat cat = new Cat();
		
		FileOutputStream fos = new FileOutputStream("/home/bharat/Documents/cat.ser");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(cat);
		oos.close();
		
		FileInputStream fis = new FileInputStream("/home/bharat/Documents/cat.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Cat cat2 = (Cat)ois.readObject();
		ois.close();
		System.out.println(" s == " + cat2.s + " i == " + cat2.i);
	}
}
