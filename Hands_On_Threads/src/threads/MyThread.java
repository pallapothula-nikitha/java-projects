package threads;

public class MyThread extends Thread{
	public synchronized void run() {
		String threadName = Thread.currentThread().getName();
		System.out.println("The thread name is:"+ threadName);
//		for(int i=0;i<5;i++)
//			System.out.println("The thread name is:"+ threadName+" "+i);
//		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyThread t= new MyThread();
		t.start();
		String threadName = Thread.currentThread().getName();
		for(int i=0;i<1000;i++)
		System.out.println("The thread name main is " +threadName);
	
		MyThread1 t6= new MyThread1();
		MyThread2 t7= new MyThread2();
		t6.start();
		t7.start();

	}

}
