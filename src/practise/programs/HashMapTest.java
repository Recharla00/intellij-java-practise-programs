package practise.programs;

import java.util.HashMap;
import java.util.Map;

public class HashMapTest {
        public static void main(String[] args) {
            Map<String, String> map = new HashMap<>();
            map.put("FB", "Facebook");
            map.put("Ea", "Earth");
            map.put("FB", "Facebook"); // duplicate key-value, not allowed.
            map.put("FB", "Facebook1");
            //map.put("FB", "Facebook2");

            System.out.println("FB hashCode: " + "FB".hashCode()); // 2236
            System.out.println("Ea hashCode: " + "Ea".hashCode()); // 2236

            System.out.println("Map: " + map);
        }
    }
