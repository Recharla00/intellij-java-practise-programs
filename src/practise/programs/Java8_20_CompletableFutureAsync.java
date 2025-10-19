package practise.programs;

import java.util.concurrent.CompletableFuture;

public class Java8_20_CompletableFutureAsync {
    static void main(String[] args) throws Exception{

        // CompletableFuture class used for writing asynchronous (non-blocking) code and
        // Lets you run tasks in the background and continue with other work.
        CompletableFuture<String> async1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "your async task is completed and ready now.";
        });
        // Do other work while your async task is being executed
        System.out.println("Doing other task..");

        // Get result (waits if not ready yet)
        String result = async1.get();
        System.out.println("result:"+result);

        //Chaining with thenApply() / thenAccept()
        CompletableFuture.supplyAsync(() -> "Pizza")
                .thenApply(pizza -> pizza + " with cheese")   // transform result
                .thenAccept(finalPizza -> System.out.println("Eating " + finalPizza)); // consume result

        // Combining Two Futures
        CompletableFuture<String> dough = CompletableFuture.supplyAsync(() -> "Dough");
        CompletableFuture<String> sauce = CompletableFuture.supplyAsync(() -> "Sauce");

        CompletableFuture<String> pizza = dough.thenCombine(sauce,
                (d, s) -> d + " + " + s + " => Pizza");

        System.out.println(pizza.get());

        //Summary
        //CompletableFuture = handle async tasks easily.
        //supplyAsync() → run task in background (returns value).
        //runAsync() → run task in background (no return).
        //thenApply() → transform result.
        //thenAccept() → consume result.
        //thenCombine() → combine two futures.
        //get() → wait for result (blocking).
    }
}
