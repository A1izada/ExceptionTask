public class FinallyExample {
    public static void run() {
        try {
            int x = 5 / 0;
        }catch (ArithmeticException e) {
            System.out.println("Exception in ArithmeticException");
        }finally{
            System.out.println("Finally block");
        }
    }
}
