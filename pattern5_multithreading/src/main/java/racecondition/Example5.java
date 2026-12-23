package racecondition;

import java.util.concurrent.*;

public class Example5 {

    public static void main(String[] args) {

        ExecutorService safePool = new ThreadPoolExecutor(16, 100, 60L,
                TimeUnit.SECONDS, new ArrayBlockingQueue<>(500), new ThreadPoolExecutor.CallerRunsPolicy());

        /*
            Problem 1: Blocking operations:

            By default, supplyAsync() uses ForkJoinPool.commonPool()
            Suppose callExternalApi() takes 5 seconds to respond.
            During those 5 seconds, the worker thread is blocked waiting for the external API.
            The common pool has a limited number of worker threads, typically related to the number of available processors.
            If many workers are blocked, fewer threads remain available to execute other tasks.
            This can cause thread starvation and poor application throughput.

            Problem 2: Shared pool across the application:

            The common ForkJoinPool is shared by different parts of the JVM.
            For example:
            - Your CompletableFuture tasks may use it.
            - Parallel streams may use it.
            - Other libraries may use it.
            If your application submits many blocking tasks, it can affect unrelated operations that depend on the same pool.

            Problem 3: Limited control:

            When you use the common pool, you have less control over:
            - Number of worker threads.
            - Queueing and task rejection policies.
            - Thread naming.
            - Isolation between different workloads.
            - Shutdown and lifecycle management.

            Solution: Define a dedicated executor for your application workload.
                      You can configure the pool size, thread naming, queue capacity and
                      rejection policy using ThreadPoolExecutor when you need more control.
         */
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
                System.out.println(Thread.currentThread().getName());
                callExternalAPI();
                return 100;
            }, safePool);

        System.out.println(future.join());

        safePool.shutdown();
    }

    private static void callExternalAPI() {
        System.out.println("External API takes 5 s to respond");
    }
}
