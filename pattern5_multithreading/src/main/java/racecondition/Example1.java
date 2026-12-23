package racecondition;

public class Example1 {

    static int counter = 0;

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            int localT1 = 10;
            counter += localT1;
        });

        Thread t2 = new Thread(() -> {
            int localT2 = 20;
            counter += localT2;
        });

        t1.start();
        t2.start();

        // main waits for thread t1 and t2 to get completed
        t1.join();
        t2.join();

        System.out.println(counter);

        // Thread life cycle
        Thread t3 = new Thread(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex){
                Thread.currentThread().interrupt();
            }
        });

        System.out.println(t3.getState()); // NEW
        t3.start();
        System.out.println(t3.getState()); // RUNNABLE
        Thread.sleep(500);
        System.out.println(t3.getState()); // TIMED_WAITING
        t3.join();
        System.out.println(t3.getState()); // TERMINATED
    }
}
