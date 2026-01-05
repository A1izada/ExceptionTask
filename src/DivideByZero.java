public class DivideByZero {
    public static void run(){
        try{
            int a = 10;
            int b = 0;
            int divide = a / b;
            System.out.println("Divide: " + divide);
        } catch (ArithmeticException e){
            System.out.println("Divide by zero");
        }
    }
}
