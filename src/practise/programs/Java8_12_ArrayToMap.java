package practise.programs;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8_12_ArrayToMap {
    static void main(String[] args) {
        String[] arr = {"a","b","c","d"};

        Map<String, Long> map = Arrays.stream(arr)
                .collect(Collectors.toMap(c -> c, c -> (long) c.length()));
        System.out.println("map:"+map);

        String[] items = {"apple", "banana", "apple", "orange","banana", "apple", "orange"};
        Map<String, Integer> itemCounts = Arrays.stream(items)
                .collect(Collectors.toMap(
                        item -> item,
                        item -> 1, // Initial count for each item
                        Integer::sum // Merge function: sum up counts for duplicate keys
                ));
        System.out.println(itemCounts);
     }
}
