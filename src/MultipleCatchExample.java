public class MultipleCatchExample {
    public static void run() {
        try {
            String s = null;
            System.out.println(s.length());
        } catch (ArithmeticException e) {
            System.out.println("Riyazi xeta!");
        } catch (NullPointerException e) {
            System.out.println("NullPointer xetasi!");
        }
    }
}

