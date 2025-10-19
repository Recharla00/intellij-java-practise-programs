package practise.programs;

import java.util.*;
import java.util.stream.Collectors;

public class FindDuplicateInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 2, 5, 1, 7, 3};

        Set<Integer> set = new HashSet<>();
        Set<Integer> duplicateSet = new HashSet<>();
        for (int num : arr) {
            if (!set.add(num)) {   // add() returns false if already present
                duplicateSet.add(num);
            }
        }
        System.out.println("Using Set - Duplicates: " + duplicateSet);

        // using Map way (count frequencies)
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        System.out.println("Using Map :");
        freq.entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> System.out.println(entry.getKey() + " is duplicate"));

        // using java 8 streams
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = Arrays.stream(arr)
                .filter(n -> !seen.add(n))   // if already seen → duplicate
                .boxed()
                .collect(Collectors.toSet());
        System.out.println("Using Java 8 - Duplicates: " + duplicates);

        // Collectors.toMap(keyMapper, valueMapper, (v1, v2) -> v1 + ", " + v2)
    }
}
