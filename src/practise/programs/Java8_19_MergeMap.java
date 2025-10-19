package practise.programs;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Java8_19_MergeMap {
    static void main(String[] args) {
        // basic syntax Collectors.toMap( keyMapper, valueMapper, mergeFunction )
        List<String> list = Arrays.asList("apple", "banana", "oranges");
        Map<Integer, String > items = list.stream()
                .collect(Collectors.toMap(String::length, n -> n));
        System.out.println("items:"+items);

        //Problem: If two elements map to the same key, it throws an IllegalStateException.
        List<String> listDuplicates = Arrays.asList("apple", "banana", "orange","apple");
        Map<String, Integer> map = listDuplicates.stream()
                .collect(Collectors.toMap(
                        item -> item,             // key = fruit name
                        item -> 1,                // value = count = 1
                        Integer::sum              // merge function (add counts)
                ));
        System.out.println("listDuplicates:"+map);

        // Advanced Example: Keep Longest String if Key Collides
        List<String> words = Arrays.asList("cat","dog","bat", "caterpillar");
        Map<Integer, String> mapCollide = words.stream()
                .collect(Collectors.toMap(
                        String::length,          // key = length
                        word -> word,            // value = word
                        (s1, s2) -> s1.length() >= s2.length() ? s1 : s2  // merge rule
                ));
        System.out.println("mapCollide:"+mapCollide);

        // Advanced Example: overwrite with existing Key if Collides
        Map<Integer, String> mapOverWriteKey = words.stream()
                .collect(Collectors.toMap(
                        String::length,          // key = length
                        word -> word,            // value = word
                        (s1, s2) -> s2  // merge rule
                ));
        System.out.println("mapOverWriteKey:"+mapOverWriteKey);
    }
}
