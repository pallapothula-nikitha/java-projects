package callables;

import java.util.concurrent.Callable;

public class MyCallable implements Callable<String>{
	private String msg;
	public MyCallable(String m) {
		msg = m;
	}
	@Override
	public String call() throws Exception  {
		Thread.sleep(1000);
		return "Processed " + msg;
	}
	
	
}
