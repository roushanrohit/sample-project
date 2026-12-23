package racecondition;

import java.util.concurrent.*;

public class Example2 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newCachedThreadPool();
        Callable<Integer> callableTask = () -> {
            Thread.sleep(20000);
            return 100;
        };

        Future<Integer> future = executorService.submit(callableTask);
        System.out.println("Task Submitted");

        // Blocks the main thread until result is available
        Integer result = future.get();

        System.out.println(result);


        /* We can pass Runnable reference also, to the submit method,
           provided we give a predefined result value to the overloaded
           executor.submit(Runnable task, T result) method.

           Because Runnable cannot compute and return a new value at runtime,
           passing 200 to submit(task, 200) only works if you already know the result before the task runs
           (or if you mutate a shared object inside run() and pass that object reference as the result).
           For any task that actually calculates a result, stick with Callable.
         */
        Runnable runnableTask = () -> {
            try {
                Thread.sleep(20000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        // Pass the predetermined return value (100) as the second argument
        future = executorService.submit(runnableTask, 200);

        System.out.println("Task submitted using Runnable");

        // Blocks until task finishes, then returns 100
        result = future.get();

        System.out.println(result);

        executorService.shutdown();
    }
}
