package practise.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Java8_2_ReturnSquares {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, -2, 3, 4, 5, 6,10);
        List<Integer> squares = list.stream()
                .map(n -> n * n)
                .toList();

        System.out.println("SQUARES : "+squares); // [2, 4, 6]

    }
}
