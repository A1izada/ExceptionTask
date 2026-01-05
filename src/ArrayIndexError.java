public class ArrayIndexError {
    public static void run() {
        try{
            int [] array = {1,2,3};
            System.out.println(array[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException");
        }
    }

}
