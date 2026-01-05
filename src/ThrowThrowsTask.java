public class ThrowThrowsTask {

    public static void run(int age) {
        try {
            CheckAge.checkAge(age);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());

        }
    }
}
