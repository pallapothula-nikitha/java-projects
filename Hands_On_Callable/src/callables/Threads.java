package callables;

import java.util.concurrent.CompletableFuture;

public class Threads extends Thread {
    public void run() {
    	
    	CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> "Hello")
                .thenApply(msg -> msg + " morning")
                .thenAccept(System.out::println);
    	
        CompletableFuture<String> f1 = CompletableFuture.supplyAsync(() -> "Hi");

        
        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> "Bro");
        
        f1.thenCombine(f2,(a,b) -> a+" " + b)
        .thenAccept(System.out::println);
        
        CompletableFuture<Void> f = f1.thenAcceptBoth(f2, (a,b)->{
        	System.out.println(a +" " + b);
        });
        
        future.join(); // Wait for the async task to complete
        f.join();
        
        CompletableFuture<String> fut = CompletableFuture.supplyAsync(()->{
        	if(true) throw new RuntimeException("Boom");
        	return "OK";
        });
        fut.exceptionally(ex -> "Recovered")
        .thenAccept(System.out::println);
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t = new Threads();
        Thread t1 = new Threads();
        t.setDaemon(true);
        Thread.sleep(1000);
        try {
        t.start();
        t1.start();
      t.join();  // Wait for thread t to finish
        t1.join(); // Wait for thread t1 to finish
        }catch(Exception e) {
        	e.printStackTrace();
        }

        

        System.out.println("Program ends here.");
    }
}
