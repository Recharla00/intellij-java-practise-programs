package practise.programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Java8_6_MaxMin {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 3, 56, 21);

        Optional<Integer> max = list.stream().max(Comparator.naturalOrder());
        Optional<Integer> min = list.stream().min(Integer::compareTo);
        //Optional<Integer> min = list.stream().min(Comparator.naturalOrder()); //Another way

        System.out.println("Max: " + max.orElse(null)); // 56
        System.out.println("Min: " + min.orElse(null)); // 3
    }
}
