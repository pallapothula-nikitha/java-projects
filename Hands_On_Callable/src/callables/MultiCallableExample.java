package callables;

import java.util.concurrent.*;
import java.util.*;

public class MultiCallableExample {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Create multiple Callable tasks
        Callable<String> weatherTask = () -> {
            Thread.sleep(1000);
            return "Weather: Sunny";
        };

        Callable<String> stockTask = () -> {
            Thread.sleep(1500);
            return "Stock: 15,000 points";
        };

        Callable<String> newsTask = () -> {
            Thread.sleep(1200);
            return "News: Java 21 released!";
        };

        // Add tasks to a list
        List<Callable<String>> tasks = Arrays.asList(weatherTask, stockTask, newsTask);

        // Submit all tasks and get futures
        String futures = executor.invokeAny(tasks);
        System.out.println(futures);

        List<Future<String>> future = executor.invokeAll(tasks);
        // Print results
        for (Future<String> fu : future) {
            System.out.println(fu.get());
        }
        
        executor.shutdown();
    }
}
