package practise.programs;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Java8_21_SortMapValues {
    static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("A", 30);
        map.put("B", 10);
        map.put("C", 20);
        map.put("C", 40);
        map.put("D", 50);

        Map<String, Integer> sortedMap = map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue()) // ascending
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new  // maintain sorted order
                ));

        System.out.println(sortedMap); // {B=10, C=20, A=30}
    }

}
