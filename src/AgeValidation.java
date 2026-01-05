public class AgeValidation {

    public static void run(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120");
        }
        System.out.println("Age is: " + age);
    }
}
