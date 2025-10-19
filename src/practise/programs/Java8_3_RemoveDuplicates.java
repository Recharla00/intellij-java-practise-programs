package practise.programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Java8_3_RemoveDuplicates {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 2, 3, 4, 4, 5,5,5);

        if(!list.isEmpty()) {
            List<Integer> unique1 = list.stream().distinct().toList();
            System.out.println("unique1:" + unique1);

            Set<Integer> unique2 = new HashSet<Integer>(list);
            System.out.println("unique2:" + unique2);

            Set<Integer> unique3 = list.stream().collect(Collectors.toUnmodifiableSet());
            System.out.println("unique3:" + unique3);
        }
    }
}
