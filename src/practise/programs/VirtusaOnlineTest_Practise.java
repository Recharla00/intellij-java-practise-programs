package practise.programs;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class VirtusaOnlineTest_Practise {
    static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("C", 30);
        hashMap.put("A", 10);
        hashMap.put("B", 20);
        hashMap.put(null,50);
        hashMap.put(null,null);
        System.out.println("HashMap with 1 null:"+hashMap);

        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("B", 2);
        linkedHashMap.put("A", 1);
        linkedHashMap.put(null,50);
        linkedHashMap.put(null,null);
        System.out.println("linkedHashMap with 1 null:"+linkedHashMap); // {B=2, A=1} -> maintains order

        Map<String, Integer> treeMap = new TreeMap<>();
        //treeMap.put(null,40); // Null key insertion is not possible, null values are allowed
        treeMap.put("C", 30);
        treeMap.put("A", 10);
        treeMap.put("B", 20);
        treeMap.put(null,50);
        treeMap.put(null,null);
        System.out.println("treeMap with 1 null:"+treeMap);  // Output: {A=10, B=20, C=30}  // Sorted by key

        String s1 = new String("hello");
        String s2 = "hello";

        System.out.println(s1 == s2); // ❌ false (different objects)
        System.out.println(s1.equals(s2)); // ✅ true (same content)

        String s3 = s1.intern(); // s3 now refers to the pooled string
        System.out.println(s3 == s2); // ✅ true (both from String Pool)
    }

    
}
