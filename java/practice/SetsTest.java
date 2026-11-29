import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetsTest {
    public static void main (String[] args) {
        Set<Integer> ids = new HashSet<>();
        ids.add(123);
        ids.add(456);
        ids.add(789);
        ids.add(123); // Duplicate entry, will not be added again
        
        System.out.println("Unique IDs:");
        System.out.println(ids);

        System.out.println("Contains 456? " + ids.contains(456));

        // Using TreeSet to store names in sorted order
        TreeSet<String> names = new TreeSet<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("Alice"); // Duplicate entry, will not be added again

        System.out.println("Names in sorted order:");
        System.out.println(names);

        System.out.println("First name: " + names.first());
        System.out.println("Last name: " + names.last()); 
    }
}
