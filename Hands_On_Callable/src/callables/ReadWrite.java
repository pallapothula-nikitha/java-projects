package callables;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWrite extends Thread{
	private final ReadWriteLock rwLock = new ReentrantReadWriteLock();
	private final Lock readLock = rwLock.readLock();
	private final Lock writeLock = rwLock.writeLock();
	
	private int value = 0;
	public int read() {
		readLock.lock();
		try {
			return value;
		}
		finally {
			readLock.unlock();
		}
	}
	
	public void write(int v) {
		writeLock.lock();
		try {
			value = v;
		}finally {
			writeLock.unlock();
		}
	}
	
	public static void main(String[] args) {
		ReadWrite rw = new ReadWrite();

		    Runnable reader = () -> {
		        for (int i = 0; i < 5; i++) {
		            System.out.println("Read: " + rw.read());
		            try {
		                Thread.sleep(200);
		            } catch (InterruptedException e) {
		                e.printStackTrace();
		            }
		        }
		    };

		    Runnable writer = () -> {
		        for (int i = 0; i < 5; i++) {
		            rw.write(i * 10);
		            System.out.println("Wrote: " + (i * 10));
		            try {
		                Thread.sleep(150);
		            } catch (InterruptedException e) {
		                e.printStackTrace();
		            }
		        }
		    };

		    Thread t1 = new Thread(writer);
		    Thread t2 = new Thread(reader);

		    t1.start();
		    t2.start();
	

		
		
		
	}

}
