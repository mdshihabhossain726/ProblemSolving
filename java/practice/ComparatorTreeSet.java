
import java.util.Comparator;
import java.util.TreeSet;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class ComparatorTreeSet {
    public static void main(String[] args) {

        Comparator<Student> comp = (s1, s2) -> {
            int result = Integer.compare(s2.marks, s1.marks);

            if (result == 0) {
                return s1.name.compareTo(s2.name);
            }

            return result;
        };

        TreeSet<Student> students =
                new TreeSet<>(comp);

        students.add(new Student("Rahim", 75));
        students.add(new Student("Karim", 90));
        students.add(new Student("Shihab", 85));
        students.add(new Student("Srabone", 95));

        System.out.println("Student Ranking:");

        for (Student s : students) {
            System.out.println(
                    s.name + " - " + s.marks);
        }
    }
}
