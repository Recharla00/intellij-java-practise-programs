package practise.programs;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class CollectionTest {
    public static void main(String[] args) {
        //Collections.synchronizedList(new ArrayList<>().add(10));
        TreeSet<Integer> ts=new TreeSet<Integer>();
        ts.add(10);
        ts.add(13);
        ts.add(9);
        ts.add(14);
        ts.add(7);
        //ts.add(null);
        ts.add(10);
        System.out.println("TreeSet:"+ts);
        // null insertion is not possible in Treeset

        HashSet<Integer> hs=new HashSet<Integer>();
        hs.add(10);
        hs.add(13);
        hs.add(9);
        hs.add(14);
        hs.add(7);
        hs.add(null);
        hs.add(10);
        hs.add(null);
        hs.add(null);
        hs.add(null);
        hs.add(null);
        System.out.println("HashSet:"+hs);
        // null insertion is possible only once in Hashset

        LinkedHashSet<Integer> lhs=new LinkedHashSet<Integer>();
        lhs.add(10);
        lhs.add(13);
        lhs.add(9);
        lhs.add(14);
        lhs.add(7);
        lhs.add(null);
        lhs.add(10);
        lhs.add(null);
        lhs.add(null);
        lhs.add(20);
        lhs.add(null);
        System.out.println("LinkedHashSet:"+lhs);
        // null insertion is possible only once in Hashset
    }

}
