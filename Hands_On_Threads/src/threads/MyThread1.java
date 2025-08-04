package threads;

public class MyThread1 extends Thread{
	public synchronized void run() {
		String threadName = Thread.currentThread().getName();
		for(int i=0;i<1000;i++)
		System.out.println("The thread name is " +threadName+ " "+i);
	}
	
}
