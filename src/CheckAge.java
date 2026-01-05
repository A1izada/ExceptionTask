public class CheckAge {
    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age invalid");
        }
        System.out.println("Age valid");

    }
}
