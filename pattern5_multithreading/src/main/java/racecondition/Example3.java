package racecondition;

import java.util.concurrent.*;

public class Example3 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService safePool = new ThreadPoolExecutor(16, 100, 60L,
                TimeUnit.SECONDS, new ArrayBlockingQueue<>(500), new ThreadPoolExecutor.CallerRunsPolicy());
        Callable<Integer> callable = () -> {
            Thread.sleep(2000);
            return 100;
        };
        Future<Integer> future = safePool.submit(callable);
        System.out.println("Task Submitted");
        System.out.println(future.get());
        safePool.shutdown();
    }
}
