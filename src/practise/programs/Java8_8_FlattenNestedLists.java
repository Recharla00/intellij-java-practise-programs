package practise.programs;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class Java8_8_FlattenNestedLists {
    static void main(String[] args) {

        List<List<String>> lists = Arrays.asList(List.of("Recharla"), List.of("Prasad"), List.of("Deekshitha"));
        System.out.println(lists);

        List<String> list1 = lists.stream()
                .flatMap(List :: stream)
                .toList();
        System.out.println("list1:"+list1);

        List<String> list2 = lists.stream()
                .flatMap(Collection::stream)
                .toList();
        System.out.println("Recommended way list2:"+list2); // [A, B, C, D]
    }
}
