import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListTest {
    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<>();

        students.add("Rahim");
        students.add("Karim");
        students.add("Sakib");
        students.add("Srabone");
        students.add("Shihab");

        // Remove student
        students.remove("Sakib");

        // Search student
        if (students.contains("Shihab")) {
            System.out.println("Student Found: Shihab");
        }

        // Iterator
        System.out.println("Student List:");

        Iterator<String> it = students.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
