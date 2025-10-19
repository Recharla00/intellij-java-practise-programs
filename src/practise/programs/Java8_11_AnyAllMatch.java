package practise.programs;

import java.util.Arrays;
import java.util.List;

public class Java8_11_AnyAllMatch {
    static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2, 4, 6);

        boolean anyEven = list.stream().anyMatch(n -> n ==2); // true
        boolean allEven = list.stream().allMatch(n -> n % 2 == 0); // true

        System.out.println("anyEven:"+anyEven);
        System.out.println("allEven:"+allEven);
    }
}
