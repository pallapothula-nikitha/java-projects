package synchornize;

public class Main extends Thread{
	public void run() {
		while(!Thread.currentThread().isInterrupted()) {
			System.out.println("Working ");
			try {
				Thread.sleep(100);
			}catch(InterruptedException e) {
				System.out.println("Thread was interuppted");
				Thread.currentThread().interrupt();
				break;
			}
		}
		System.out.println("Thread exiting ...");
	}
	public static void main(String[] args) {
		Main t = new Main();
		t.start();
		
		
		t.interrupt();
		
		Printer p = new Printer();
		//p.interrupt();
		p.printMessage("xssdfffds");
	}

}
