public class SingleCatchExample {
    public static void run() {
        try {
            int a = 10 / 0;
            int[] array = new int [3];
            System.out.println(array[5]);
        }catch (Exception e) {
            System.out.println("Exception");
        }
    }

}
