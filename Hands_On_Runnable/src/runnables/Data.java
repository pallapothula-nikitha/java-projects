package runnables;

public class Data  {
	private int msg;
	public synchronized  void setData(int l) {
		System.out.println("Writngs " + l);
		msg =l;
		System.out.println("Completed writing msg "+ msg);
		
	}
	public synchronized int getData() {
		System.out.println("Starting to read msg "+msg);
		int m =msg;
				System.out.println("COmpleting reading msg " + msg);
		return m;
	}
}
