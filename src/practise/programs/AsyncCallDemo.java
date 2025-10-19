package practise.programs;

import java.util.concurrent.CompletableFuture;

public class AsyncCallDemo {
    public static void main() {
        CompletableFuture.supplyAsync(() -> "Hello")
                .thenAccept(msg -> System.out.println(msg));

        CompletableFuture.runAsync(() -> {
            System.out.println("Async Task");
        });
    }
}
