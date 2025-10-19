package practise.programs;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8_10_FirstNonRepeatCharacter {
    static void main(String[] args) {
        String s = "PrasadP";

        Optional<Character> result = s.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(e -> e.getKey())
                .findFirst();
        System.out.println("Non Repeat Character:"+result.orElse(null));

    }
}
