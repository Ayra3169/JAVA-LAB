
import java.util.*;

class SetMapOperationsDemo {
    public static void main(String[] args) {

        // 1. HashSet Operations
        HashSet<Integer> hs = new HashSet<>();

        hs.add(30);
        hs.add(10);
        hs.add(20);
        hs.add(10);  // Duplicate ignored

        System.out.println("HashSet: " + hs);

        hs.remove(20);
        System.out.println("After Removal: " + hs);

        System.out.println("Contains 10? " + hs.contains(10));
        System.out.println("HashSet Size: " + hs.size());


        // 2. TreeSet Operations
        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(30);
        ts.add(10);
        ts.add(20);
        ts.add(10);  // Duplicate ignored

        System.out.println("\nTreeSet: " + ts);

        ts.remove(20);
        System.out.println("After Removal: " + ts);

        System.out.println("First Element: " + ts.first());
        System.out.println("Last Element: " + ts.last());
        System.out.println("Contains 30? " + ts.contains(30));


        // 3. HashMap Operations
        HashMap<Integer, String> hm = new HashMap<>();

        hm.put(1, "Apple");
        hm.put(2, "Banana");
        hm.put(3, "Mango");

        System.out.println("\nHashMap: " + hm);

        // Adding duplicate key updates its value
        hm.put(2, "Orange");

        System.out.println("After Updating: " + hm);

        hm.remove(3);

        System.out.println("After Removal: " + hm);
        System.out.println("Value of Key 1: " + hm.get(1));
        System.out.println("Contains Key 2? " + hm.containsKey(2));
        System.out.println("Contains Value Apple? " + hm.containsValue("Apple"));


        // 4. TreeMap Operations
        TreeMap<Integer, String> tm = new TreeMap<>();

        tm.put(30, "Rahul");
        tm.put(10, "Aman");
        tm.put(20, "Priya");

        System.out.println("\nTreeMap: " + tm);

        tm.put(20, "Neha");

        System.out.println("After Updating: " + tm);

        tm.remove(30);

        System.out.println("After Removal: " + tm);
        System.out.println("Value of Key 10: " + tm.get(10));
        System.out.println("First Key: " + tm.firstKey());
        System.out.println("Last Key: " + tm.lastKey());

    }
}
