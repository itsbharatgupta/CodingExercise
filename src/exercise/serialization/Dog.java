package exercise.serialization;

import java.io.Serializable;

public class Dog implements Serializable {

	private static final long serialVersionUID = -2737316363229729457L;
	int i = 10;
	int j = 20;
	transient int k = 30; // not serializable
	static int l = 40; // static variable accessed from here only not from deserialized objects
	// The static field Dog.l should be accessed in a static way
	final int m = 50;
}
