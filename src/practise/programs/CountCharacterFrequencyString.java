package practise.programs;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountCharacterFrequencyString {
    public static void main(String[] args) {
        String str = "Prasad Recharla";
        Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : str.toLowerCase().toCharArray()) {
            if (c != ' ') { // ignore spaces
                freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
            }
        }
        System.out.println("Using loop:"+freqMap);

        Map<Character, Long> freqMapJava8 = str.toLowerCase().chars() // IntStream of characters
                .mapToObj(c -> (char)c)                // convert to Character
                .filter(c -> c != ' ')                 // ignore spaces
                .collect(Collectors.groupingBy(Function.identity() , Collectors.counting()));

        System.out.println("Using Java 8:"+freqMapJava8);
    }
}
