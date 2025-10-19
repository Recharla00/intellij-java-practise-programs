package practise.programs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8_4_CountOccurrencesMap {

    static void main(String[] args) {
        Map<String, Integer> map = Stream.of("Prasad","Deeksha","Advi","Advi","Advi", "Aryan")
                .collect(Collectors.toMap(Function.identity(), String::length, (a, b)-> b));
        System.out.println("Map with char count:"+map);

        Map<String, Long> mapGroupBy = Arrays.asList("Prasad","Deeksha","Advi","Advi","Advi","Advi", "Aryan","Aryan")
                .stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("mapGroupBy:"+mapGroupBy);


        List<? extends Number> numbers = new ArrayList<Integer>(); // OK
        //numbers.add(1);   // ❌ Compile error (can't add)
        //Number n = numbers.get(0); // ✅ Safe to read as Number

    }
}
