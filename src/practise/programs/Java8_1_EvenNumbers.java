package practise.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Java8_1_EvenNumbers {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> evens = list.stream()
                .filter(n -> n % 2 == 0)
                .toList();

        System.out.println("EVEN:"+evens); // [2, 4, 6]

        List<Integer> odds = List.of(4,5,7,2,1,3).stream()
                .filter(n -> n % 2 != 0)
                .toList();

        System.out.println("ODD:"+odds);

        Runnable r = () -> System.out.println("Functional Interface");
        r.run();
    }
}
