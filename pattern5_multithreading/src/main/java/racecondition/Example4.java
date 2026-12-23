package racecondition;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Example4 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // supplyAsync -- when your task returns a value.
        CompletableFuture<String> customerFuture =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return "Customer Details";
                });

        // runAsync -- when your task doesn't return a value.
        CompletableFuture<Void> accountFuture =
                CompletableFuture.runAsync(() -> {
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });

        // thenAccept() registers a callback rather than blocking main.
        CompletableFuture<Void> result = customerFuture.thenAccept(System.out::println);

        // we don't have to block the main thread, we can execute other business logic here...

        /*
           thenCombine -- when two independent asynchronous operations need to run in parallel and
           their results need to be combined.
         */
        CompletableFuture<Integer> future1 = CompletableFuture.supplyAsync(() -> 100);
        CompletableFuture<Integer> future2 = CompletableFuture.supplyAsync(() -> 200);
        CompletableFuture<Integer> ans = future1.thenCombine(future2, (a, b) -> a + b);
        System.out.println(ans.get());

        // handle()
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> 2999).handle((ans2, exception) -> {
                                                if (exception != null) { return 0; }
                                                return ans2 * 2;
                                            });
        System.out.println(future.get());

        // whenComplete()
        CompletableFuture.supplyAsync(() -> 999).whenComplete((ans3, exception) -> {
                                                if (exception != null) {
                                                    System.out.println("Failed");
                                                } else {
                                                    System.out.println("Result: " + ans3);
                                                }
                                            });

        System.out.println("Main thread completed");

        result.join();
    }
}
