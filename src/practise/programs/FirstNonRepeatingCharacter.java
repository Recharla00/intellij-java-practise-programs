package practise.programs;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstNonRepeatingCharacter {
    static void main(String[] args) {
        String str = "prasadprs";
        char result1 = findFirstNonRepeating(str);
        if (result1 != 0) {
            System.out.println("Using Naive for loop - First non-repeating char: " + result1);
        } else {
            System.out.println("No unique character found");
        }

        // Efficient Approach (HashMap / LinkedHashMap) ✅ Step 1: Count frequencies
        Map<Character, Integer> freq = new LinkedHashMap<>(); // keeps order
        for (char c : str.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        // Step 2: Find first char with count = 1
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("Using LinkedHashMap - First non-repeating character: " + entry.getKey());
                break;
            }
        }

        // Java 8 Streams Solution
        Character result = str.chars()  // IntStream of chars
                .mapToObj(c -> (char) c)     // convert to Character stream
                .collect(Collectors.groupingBy(
                        c -> c,                 // group by character
                        LinkedHashMap::new,     // preserve order
                        Collectors.counting()   // count frequency
                ))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)  // only non-repeating
                .map(Map.Entry::getKey)          // get the character
                .findFirst()                     // first non-repeating
                .orElse(null);                   // default if none
        System.out.println("Using Java 8 - First non-repeating character: " + result);
    }

    static char findFirstNonRepeating(String str) {
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            boolean repeating = false;

            // Check if character repeats
            for (int j = 0; j < str.length(); j++) {
                if (i != j && str.charAt(j) == c) {
                    repeating = true;
                    break;
                }
            }

            // If not repeating, return it
            if (!repeating) {
                return c;
            }
        }
        return 0; // no unique char
    }
}
