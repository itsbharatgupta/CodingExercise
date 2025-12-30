package exercise.singleton;

import java.io.Serializable;

public class Earphone implements Cloneable, Serializable{

	private static final long serialVersionUID = -4513198518749101076L;
	volatile private static Earphone _instance = null;
	private int i;
	
	private Earphone(int i) {
		this.i = i;
	}
	
	public static Earphone getInstance() {
		if (_instance == null) {
			synchronized (Earphone.class) {
				if (_instance == null) {
					_instance = new Earphone(4);
				}
			}
		}
		return _instance;
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		throw new CloneNotSupportedException();
	}
	
	protected Object readResovle() {
		return _instance;
	}
}
