
import java.util.concurrent.*;

public class ConcurrencyDemo {

    public static void main(String[] args) throws Exception {

        // 1. Callable and Future
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<Integer> task = () -> {
            System.out.println("Callable task running...");
            Thread.sleep(1000);
            return 100;
        };

        Future<Integer> future = executor.submit(task);

        System.out.println("Waiting for result...");
        System.out.println("Callable Result: " + future.get());

        executor.shutdown();

        // 2. CompletableFuture using supplyAsync()
        CompletableFuture<Integer> futureResult =
                CompletableFuture.supplyAsync(() -> {
                    System.out.println("CompletableFuture running...");
                    return 200;
                });

        System.out.println("CompletableFuture Result: "
                + futureResult.get());

        // 3. thenApply()
        CompletableFuture<String> message =
                CompletableFuture.supplyAsync(() -> 300)
                        .thenApply(value -> "Total: " + value);

        System.out.println(message.get());

        // 4. runAsync()
        CompletableFuture<Void> runTask =
                CompletableFuture.runAsync(() ->
                        System.out.println("Asynchronous task completed"));

        runTask.get();

        // 5. Combining two asynchronous tasks
        CompletableFuture<Integer> first =
                CompletableFuture.supplyAsync(() -> 10);

        CompletableFuture<Integer> second =
                CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Integer> combined =
                first.thenCombine(second, (a, b) -> a + b);

        System.out.println("Combined Result: " + combined.get());
    }
}
