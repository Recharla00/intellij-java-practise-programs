package practise.programs;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Java8_18_FilterMapByValueKeys {
    static void main(String[] args) {
        Map<String, Integer> salaries = new HashMap<>();
        salaries.put("Alice", 60000);
        salaries.put("Bob", 45000);
        salaries.put("Prasad", 65000);
        salaries.put("Deeksha", 45000);
        salaries.put("Advi", 70000);
        salaries.put("Advi", 8000);
        salaries.put("Aryan", 40000);

        // filter by key
        Map<String, Integer> filteredByKey = salaries.entrySet().stream()
                .filter(entry -> entry.getKey().startsWith("A"))   // filter by key
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
        System.out.println("filteredByKey:"+filteredByKey);

        // filter by value
        Map<String, Integer> filteredByValue = salaries.entrySet().stream()
                .filter(entry -> entry.getValue() > 50000)    // filter by value
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
        System.out.println("filteredByValue:"+filteredByValue);

        // filter by both key and value
        Map<String, Integer> filteredByBoth = salaries.entrySet().stream()
                .filter(entry -> entry.getKey().startsWith("P") && entry.getValue() > 60000)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
        System.out.println("filteredByBoth:"+filteredByBoth);
    }
}
