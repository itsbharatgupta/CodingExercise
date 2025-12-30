package exercise.serialization;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class Cat implements Externalizable {

	private static final long serialVersionUID = -2737316363229729457L;
	int i = 10;
	int j = 20;
	String s = "test";
	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		out.writeObject(s);
		out.writeInt(i+1);
		
	}
	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		s = (String)in.readObject();
		i = in.readInt();
		
		
	}
}
