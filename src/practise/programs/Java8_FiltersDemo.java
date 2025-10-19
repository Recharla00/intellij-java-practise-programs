package practise.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Java8_FiltersDemo {
        public static void main(String[] args) {
            List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);

            List<Integer> list1 = numbers.stream().filter(n -> n%2 == 0).toList();
            System.out.println("list1:"+list1);

            List<Integer> evens = numbers.stream()
                    .filter(n -> n % 2 == 0)
                    .collect(Collectors.toList());

            System.out.println(evens);  // [2, 4, 6]
        }
    }
