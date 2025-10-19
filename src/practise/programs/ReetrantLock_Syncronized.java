package practise.programs;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReetrantLock_Syncronized {
    static void main(String[] args) {
        Lock lock = new ReentrantLock();

        try {
            lock.lock();  // acquire lock
            System.out.println("Thread-safe section");
        } finally {
            lock.unlock(); // release lock (must do in finally)
        }
    }

}
