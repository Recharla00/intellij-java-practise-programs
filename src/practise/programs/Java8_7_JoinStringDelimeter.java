package practise.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Java8_7_JoinStringDelimeter {
    static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie");

        String joined = names.stream()
                .collect(Collectors.joining(", ", "(", "]"));

        System.out.println(joined); // [Alice, Bob, Charlie]
    }
}
