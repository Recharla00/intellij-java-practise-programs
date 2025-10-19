package practise.programs;

import java.util.Map;

public class Java8_13_TransformMapEntries {
    static void main(String[] args) {
        Map<String, Integer> map = Map.of("Prasad",1,"Deekshitha",2,"Advi",3,"Aryan",4);

        map.entrySet().stream()
                .forEach(e -> System.out.println(e.getValue()+" - "+e.getKey()));
    }
}
