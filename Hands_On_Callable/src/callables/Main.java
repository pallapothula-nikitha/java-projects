package callables;

import java.util.concurrent.Future;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.*;

public class Main {

	public static void main(String[] args) throws Exception {
		ExecutorService executor = Executors.newSingleThreadExecutor();
		MyCallable task1 = new MyCallable("Hi");
		Future<String> f = executor.submit(task1);
		
		MyCallable task2 = new MyCallable("Hello");
		Future<String> f1 = executor.submit(task2); 
		f1.cancel(false);
		//cancel(false) cancels only if the task hasn't started.
//		cancel(true) tries to interrupt a running task.
		System.out.println(f1.isCancelled());
		List<String> res = new ArrayList<>();
		res.add(f.get());
		res.add(f1.get());
		
		System.out.println(res);
		executor.shutdown();
		
	}

}
