package threads;

public class MyThread2 extends Thread{
	public synchronized void start() {
		String threadName = Thread.currentThread().getName();
		for(int i=0;i<1000;i++) {
			System.out.println("The thread name is " +threadName + " "+i);
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				System.out.println("Interrupted");
				e.printStackTrace();
			}
		}
		}
}
