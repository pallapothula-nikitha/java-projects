package callables;

import java.util.concurrent.locks.ReentrantLock;

public class Reentrant {
	private final ReentrantLock lock = new ReentrantLock();
	
	private int count =0;
	public void increment() {
		lock.lock();
		try {
			count++;
			System.out.println(count);
		}
		catch(Exception e) {
			System.out.println("I couldnt do that");
		}
		finally {
			lock.unlock();
		}
	}
	public static void main(String[] args) {
		Reentrant r = new Reentrant();

        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                r.increment();
                try {
                    Thread.sleep(100); // simulate some delay
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All threads finished.");

	}
}
