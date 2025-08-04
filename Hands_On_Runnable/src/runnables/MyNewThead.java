package runnables;
import java.util.Iterator;

public class MyNewThead extends Thread{
	@Override
	public void run() {
		String threadName = Thread.currentThread().getName();
		for(int i=0;i<1000;i++) {
			System.out.println("The thread : "+ threadName + " " + Main.data.getData());
		}
	}

}
