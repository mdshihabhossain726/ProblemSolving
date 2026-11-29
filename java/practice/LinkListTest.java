import java.util.LinkedList;

public class LinkListTest {
    public static void main(String[] args) {
        LinkedList<String> patients = new LinkedList<>();

        patients.add("Rahim");
        patients.add("Karim");
        patients.add("Sakib");
        patients.add("Srabone");

        patients.addFirst("Shihab");
        patients.addLast("Solaiman");

        patients.removeLast();

        System.out.println("Patient List:");
        for (String patient : patients) {
            System.out.println(patient);
        }
        System.out.println("First patient: " + patients.getFirst());
        System.out.println("Last patient: " + patients.getLast());
    }
}
