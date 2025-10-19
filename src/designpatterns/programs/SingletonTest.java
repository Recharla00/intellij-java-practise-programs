package designpatterns.programs;

public class SingletonTest {
    public static void main(String[] args) {
        // If asked for thread-safe + lazy loading → show Double-Checked Locking.
        SingletonSync s1 = SingletonSync.getInstance();
        SingletonSync s2 = SingletonSync.getInstance();
        System.out.println("SingletonSync: " + (s1 == s2));  // true

        // If asked for simple thread-safe → show Eager Initialization.
        SingletonSimple s3 = SingletonSimple.getInstance();
        SingletonSimple s4 = SingletonSimple.getInstance();
        System.out.println("SingletonSimple: " + (s3 == s4));  // true
    }
}
class SingletonSync {
    // 1. private static instance
    private static volatile SingletonSync instance;

    // 2. private constructor (no one else can create object)
    private SingletonSync() {}

    // 3. public static method to get instance
    public static SingletonSync getInstance() {
        if (instance == null) {  // First check (no locking)
            synchronized (SingletonSync.class) { // Class level Lock
                if (instance == null) {  // Second check (with lock)
                    instance = new SingletonSync();
                }
            }
        }
        return instance;
    }
}

class SingletonSimple {
    // eager initialization and by default thread safe
    private static final SingletonSimple instance = new SingletonSimple();
    private SingletonSimple() {}
    public static SingletonSimple getInstance() {
        return instance;
    }
}