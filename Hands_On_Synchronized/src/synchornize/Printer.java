package synchornize;

public class Printer {
	private final Object lock = new Object();
	public void printMessage(String msg) {
		synchronized(lock) {
			System.out.println(Thread.currentThread().getName() + " printing: "+msg);
			try {
				Thread.sleep(100);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
//	public void run() {
//		while(!Thread.currentThread().isInterrupted()) {
//			System.out.println("Working ");
//			try {
//				Thread.sleep(100);
//			}catch(InterruptedException e) {
//				System.out.println("Thread was interuppted");
//				Thread.currentThread().interrupt();
//				break;
//			}
//		}
//		System.out.println("Thread exiting ...");
//	}
}
