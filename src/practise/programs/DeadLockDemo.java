package practise.programs;

public class DeadLockDemo {
        private static final Object LOCK1 = new Object();
        private static final Object LOCK2 = new Object();

        public static void main(String[] args) {
            Thread t1 = new Thread(() -> {
                synchronized (LOCK1) {
                    System.out.println("Thread 1: Holding LOCK1...");
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                    System.out.println("Thread 1: Waiting for LOCK2...");
                    synchronized (LOCK2) {
                        System.out.println("Thread 1: Got LOCK2!");
                    }
                }
            });

            Thread t2 = new Thread(() -> {
                synchronized (LOCK2) {
                    System.out.println("Thread 2: Holding LOCK2...");
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                    System.out.println("Thread 2: Waiting for LOCK1...");
                    synchronized (LOCK1) {
                        System.out.println("Thread 2: Got LOCK1!");
                    }
                }
            });

            t1.start();
            t2.start();
        }
    }
