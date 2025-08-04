package runnables;

public class Main {
	public static Data data = new DataWithFlag();
	public static void main(String[] args) {
		MyNewThead t = new MyNewThead();
		t.start();
		String threadName = Thread.currentThread().getName();
		for(int i=0;i<1000;i++) {
			data.setData(i);
		//System.out.println(data.getData());}
		}
	
}
}
