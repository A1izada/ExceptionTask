public class Age {
    public static void checkAge(int age) {
        try{
            if (age < 18) {
                throw new InvalidAgeException("Invalid Age");
            }
            System.out.println("Age is valid");
        }catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }

}
