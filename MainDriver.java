package ProjectRoot;
import ProjectRoot.university.staff.Professor;

public class MainDriver {

   public static void main(String[] args) {
        System.out.println("Test 1: Valid Input");
        try {
            Professor professor =
            new Professor( "Alan Turing", "Computer Science", 75000, 15000);
            professor.display();
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("\nTest 2: Null Name Input");
        try {
            Professor professor =
            new Professor(null, "Computer Science", 75000, 15000);
            professor.display();
            
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
         System.out.println("\nTest 3: Negative salary");
        try {
            Professor professor =
            new Professor( "Alan Turing", "Computer Science", -75000, 15000);
            professor.display();
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }

}