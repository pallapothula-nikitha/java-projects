package runnables;

public class MyRunnable implements Runnable{
	public void run() {
		String threadName = Thread.currentThread().getName();
		for(int i=0;i<100;i++) {
		System.out.println(threadName+" " + i);
		try {
			Thread.sleep(100);
			
		}catch(InterruptedException e) {
			System.out.println("Interrrupted");
		}
		}
		
	}
	public static void main(String[] args) throws InterruptedException {
		Thread t = new Thread(new MyRunnable());
		t.start();
		t.join(); //With the help of join here it makes the main method to stop working and keep it for the MyRunnable here and then the main starts working
		for(int i = 0;i<204;i++) {
			System.out.println("fdzs "+ i );
		}
		
	}
}
