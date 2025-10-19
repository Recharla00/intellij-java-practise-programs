package practise.programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Java8_9_Top3MaxNumbers {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 50, 30, 40, 20);

        List<Integer> top3 = list.stream()
                .sorted(Comparator.reverseOrder())
                .limit(4)
                .toList();

        System.out.println("Top3:"+top3);
    }

}
