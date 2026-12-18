package ProjectRoot.student.registration;

public class Student implements Registrable {

    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public void register() throws InvalidRegistrationException {

        if (age < 18) {
            throw new InvalidRegistrationException(
                "Age is below 18"
            );
        }

        System.out.println("Registration successful for " + name);
    }

    public static void main(String[] args) {

        Student s1 = new Student("Aarav", 16);

        System.out.println("--- Student 1 ---");

        try {
            s1.register();
        }
        catch (InvalidRegistrationException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            System.out.println("Registration process closed.");
        }

        Student s2 = new Student("Diya", 20);

        System.out.println("--- Student 2 ---");

        try {
            s2.register();
        }
        catch (InvalidRegistrationException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            System.out.println("Registration process closed.");
        }
    }
}