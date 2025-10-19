package practise.programs;

import java.util.function.Function;

public class Java8_17_ComposeFunctionDemo {
    public static void main(String[] args) {

        // Function composition = combining two or more functions
        // so that the output of one function becomes the input of another.
        Function<Integer, Integer> square = x -> x * x;
        Function<Integer, Integer> doubleIt = x -> x * 2;

        // andThen: first square, then double
        //andThen() → apply current function first, then apply the given function.
        int result1 = square.andThen(doubleIt).apply(10);
        // (3*3)=9 → (9*2)=18
        System.out.println("andThen result: " + result1);

        // compose: first double, then square
        //compose() → apply given function first, then apply the current function.
        int result2 = square.compose(doubleIt).apply(10);
        // (3*2)=6 → (6*6)=36
        System.out.println("compose result: " + result2);
    }
}
